package com.example.DynamicQueryDemo.entity.dto.request.order;

import com.beyt.jdq.core.model.Criteria;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderFilterRequest {
    private List<Criteria> filters;
}
