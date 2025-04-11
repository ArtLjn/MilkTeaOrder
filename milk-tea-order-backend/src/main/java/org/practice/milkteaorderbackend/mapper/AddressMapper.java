package org.practice.milkteaorderbackend.mapper;

import org.practice.milkteaorderbackend.entity.Address;
import java.util.List;

public interface AddressMapper {
    List<Address> findByUserId(int userId);
    
    Address findById(int id);
    
    int insert(Address address);
    
    int update(Address address);
    
    int deleteById(int id);
    
    int clearDefaultAddress(int userId);
    
    Address findDefaultAddress(int userId);
} 