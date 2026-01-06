package com.hospital.service;

import com.hospital.dao.PositionDAO;
import com.hospital.entity.Position;

import java.util.List;

public class PositionService implements BaseService<Position> {
    private final PositionDAO positionDAO;

    public PositionService() {
        this.positionDAO = new PositionDAO();
    }

    @Override
    public boolean save(Position position) {
        return validate(position) && positionDAO.save(position);
    }

    @Override
    public boolean update(Position position) {
        return validate(position) && positionDAO.update(position);
    }

    @Override
    public boolean delete(Integer id) {
        if (id == null || id <= 0) return false;
        return positionDAO.delete(id);
    }

    @Override
    public Position findById(Integer id) {
        if (id == null || id <= 0) return null;
        return positionDAO.findById(id);
    }

    @Override
    public List<Position> findAll() {
        return positionDAO.findAll();
    }

    @Override
    public int count() {
        return positionDAO.count();
    }

    @Override
    public boolean validate(Position position) {
        if (position == null) return false;
        if (position.getPositionName() == null || position.getPositionName().trim().isEmpty()) {
            System.err.println("岗位名称不能为空");
            return false;
        }
        return true;
    }

    public Position findByName(String name) {
        if (name == null || name.trim().isEmpty()) return null;
        return positionDAO.findByName(name);
    }
}