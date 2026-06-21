package com.manager.manager.service;

import com.manager.manager.exception.BadRequestException;
import com.manager.manager.exception.ResourceNotFoundException;
import com.manager.manager.model.Position;
import com.manager.manager.repository.PositionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PositionService {
    private final PositionRepository positionRepository;

    public List<Position> getAll() {
        return positionRepository.findAll();
    }

    public Position getById(String id) {
        return positionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy chức vụ với ID: " + id));
    }

    public Position create(Position pos) {
        if (positionRepository.existsByPositionCode(pos.getPositionCode())) {
            throw new BadRequestException("Mã chức vụ '" + pos.getPositionCode() + "' đã tồn tại!");
        }
        return positionRepository.save(pos);
    }

    public Position update(String id, Position posDetails) {
        Position pos = getById(id);
        if (!pos.getPositionCode().equals(posDetails.getPositionCode()) 
                && positionRepository.existsByPositionCode(posDetails.getPositionCode())) {
            throw new BadRequestException("Mã chức vụ mới '" + posDetails.getPositionCode() + "' đã tồn tại!");
        }
        pos.setPositionCode(posDetails.getPositionCode());
        pos.setPositionName(posDetails.getPositionName());
        pos.setBaseSalaryCoefficient(posDetails.getBaseSalaryCoefficient());
        return positionRepository.save(pos);
    }

    public void delete(String id) {
        if (!positionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không tìm thấy chức vụ cần xóa!");
        }
        positionRepository.deleteById(id);
    }
}