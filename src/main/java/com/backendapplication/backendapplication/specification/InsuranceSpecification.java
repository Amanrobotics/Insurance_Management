
package com.backendapplication.backendapplication.specification;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.data.jpa.domain.Specification;

import com.backendapplication.backendapplication.Entites.InsuranceEntity;

public class InsuranceSpecification {

    public static Specification<InsuranceEntity> hasPolicyNumber(String policyNumber) {
        return (root, query, cb) ->
                policyNumber == null
                        ? null
                        : cb.like(
                                cb.lower(root.get("policeNumber")),
                                "%" + policyNumber.toLowerCase() + "%"
                          );
    }

    public static Specification<InsuranceEntity> hasStatus(String status) {
        return (root, query, cb) ->
                status == null
                        ? null
                        : cb.equal(root.get("status"), status);
    }

    public static Specification<InsuranceEntity> premiumBetween(
            BigDecimal min,
            BigDecimal max
    ) {
        return (root, query, cb) -> {
            if (min == null && max == null) return null;
            if (min != null && max != null)
                return cb.between(root.get("premiumAmt"), min, max);
            if (min != null)
                return cb.greaterThanOrEqualTo(root.get("premiumAmt"), min);
            return cb.lessThanOrEqualTo(root.get("premiumAmt"), max);
        };
    }

    public static Specification<InsuranceEntity> startDateAfter(LocalDate date) {
        return (root, query, cb) ->
                date == null
                        ? null
                        : cb.greaterThanOrEqualTo(root.get("starDate"), date);
    }
}
