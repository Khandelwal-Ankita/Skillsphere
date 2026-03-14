package com.skillsphere.skillexchange.service;

import com.skillsphere.skillexchange.Entity.Requests;
import com.skillsphere.skillexchange.dto.CreateRequestDTO;

import java.util.List;

public interface RequestsService {
    Requests createRequest(CreateRequestDTO dto);
    List<Requests> getAllRequests();
    List<Requests> getRequestsByUser(Long userId);


}
