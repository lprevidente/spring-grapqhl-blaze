package com.lprevidente.spring_graphql_blaze.common;

import java.util.Objects;
import java.util.Set;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.domain.Sort.Order;

public record MyPageRequest(int page, int pageSize, Set<MyOrder> orders) {

  public PageRequest toPageRequest() {
    return PageRequest.of(
        page,
        pageSize,
        Sort.by(orders.stream().map(MyOrder::toOrder).toList()));
  }

  public record MyOrder(Direction direction, String property) {

    public Order toOrder() {
      return new Order(direction, property);
    }

    @Override
    public boolean equals(Object o) {
      if (!(o instanceof MyOrder mySort)) {
        return false;
      }

      return Objects.equals(property, mySort.property);
    }

    @Override
    public int hashCode() {
      return Objects.hashCode(property);
    }
  }
}
