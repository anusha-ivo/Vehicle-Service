package com.vehiclemanagement.vehicle.repository;

import com.vehiclemanagement.vehicle.config.SqlProvider;
import com.vehiclemanagement.vehicle.entity.Vehicle;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class VehicleRepository {

    private final JdbcTemplate jdbcTemplate;
    private final SqlProvider sqlQueryProvider;

    public VehicleRepository(JdbcTemplate jdbcTemplate,
                             SqlProvider sqlQueryProvider) {
        this.jdbcTemplate = jdbcTemplate;
        this.sqlQueryProvider = sqlQueryProvider;
    }

    public Long createVehicle(Vehicle vehicle) {
        String insertQuery = sqlQueryProvider.getQuery("vehicle.insert");

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(insertQuery, new String[]{"id"});
            ps.setString(1, vehicle.getMake());
            ps.setString(2, vehicle.getModel());
            ps.setInt(3, vehicle.getYear());
            ps.setBigDecimal(4, vehicle.getPrice());
            ps.setBoolean(5, vehicle.getAvailable());
            return ps;
        }, keyHolder);

        return keyHolder.getKey().longValue();


    }

    public List<Vehicle> getAllVehicles() {
        String findAllQuery = sqlQueryProvider.getQuery("vehicle.findAll");

        return jdbcTemplate.query(findAllQuery, (rs, rowNum) -> {
            Vehicle vehicle = new Vehicle();
            vehicle.setId(rs.getLong("id"));
            vehicle.setMake(rs.getString("make"));
            vehicle.setModel(rs.getString("model"));
            vehicle.setYear(rs.getInt("year"));
            vehicle.setPrice(rs.getBigDecimal("price"));
            vehicle.setAvailable(rs.getBoolean("available"));
            return vehicle;
        });
    }

    public Optional<Vehicle> getVehicleById(Long id) {
        String findByIdQuery = sqlQueryProvider.getQuery("vehicle.findById");

        List<Vehicle> vehicles = jdbcTemplate.query(findByIdQuery, (rs, rowNum) -> {
            Vehicle vehicle = new Vehicle();
            vehicle.setId(rs.getLong("id"));
            vehicle.setMake(rs.getString("make"));
            vehicle.setModel(rs.getString("model"));
            vehicle.setYear(rs.getInt("year"));
            vehicle.setPrice(rs.getBigDecimal("price"));
            vehicle.setAvailable(rs.getBoolean("available"));
            return vehicle;
        }, id);

        return vehicles.stream().findFirst();
    }

    public int updateVehicle(Vehicle vehicle) {
        String updateQuery = sqlQueryProvider.getQuery("vehicle.update");

        return jdbcTemplate.update(updateQuery,
                vehicle.getMake(),
                vehicle.getModel(),
                vehicle.getYear(),
                vehicle.getPrice(),
                vehicle.getAvailable(),
                vehicle.getId()
        );
    }

    public int deleteVehicle(Long id) {
        String deleteQuery = sqlQueryProvider.getQuery("vehicle.delete");
        return jdbcTemplate.update(deleteQuery, id);
    }
}
