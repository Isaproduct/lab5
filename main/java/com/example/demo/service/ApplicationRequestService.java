package com.example.demo.service;

import com.example.demo.entity.ApplicationRequest;
import com.example.demo.entity.Operators;
import com.example.demo.repository.ApplicationRequestRepository;
import com.example.demo.repository.OperatorsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationRequestService {

    private final ApplicationRequestRepository requestRepository;
    private final OperatorsRepository operatorsRepository;

    public List<ApplicationRequest> getAllRequests() {
        return requestRepository.findAll();
    }

    public ApplicationRequest getRequestById(Long id) {
        return requestRepository.findById(id).orElse(null);
    }

    public ApplicationRequest saveRequest(ApplicationRequest request) {
        return requestRepository.save(request);
    }

    public void deleteRequest(Long id) {
        requestRepository.deleteById(id);
    }

    @Transactional
    public ApplicationRequest assignOperators(Long requestId, List<Long> operatorIds) {
        ApplicationRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        if (request.isHandled()) {
            throw new RuntimeException("Request already processed");
        }

        List<Operators> operators = operatorsRepository.findAllById(operatorIds);
        request.setOperators(operators);
        request.setHandled(true);

        return requestRepository.save(request);
    }

    @Transactional
    public void removeOperatorFromRequest(Long requestId, Long operatorId) {
        ApplicationRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        Operators operator = operatorsRepository.findById(operatorId)
                .orElseThrow(() -> new RuntimeException("Operator not found"));

        request.removeOperator(operator);
        requestRepository.save(request);
    }
}