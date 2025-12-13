package com.fa.financialReportAnalizer.model.enums;

import com.fa.financialReportAnalizer.dto.SectorTypeDto;
import lombok.Getter;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Getter
public enum SectorType {
        ENERGY(1, "Energy"), MATERIALS(2, "Materials"), CAPITAL_GOODS(3, "Capital Goods"), COMMERCIAL_PROFESSIONAL_SERVICES(4, "Commercial & Professional Services"),
    TRANSPORTATION(5, "Transportation"), AUTOMOBILES_COMPONENTS(6, "Automobiles & Components"), CONSUMER_DURABLES_APPAREL(7, "Consumer Durables & Apparel"), CONSUMER_SERVICES(8, "Consumer Services"),
    RETAILING(9, "Retailing"), FOOD_STAPLES_RETAILING(10, "Food & Staples Retailing"), FOOD_BEVERAGE_TOBACCO(11, "Food, Beverage & Tobacco"), HOUSEHOLD_PERSONAL_PRODUCTS(12, "Household & Personal Products"),
    HEALTH_CARE_EQUIPMENT_SERVICES(13, "Health Care Equipment & Services"), BANKS(14, "Banks"), DIVERSIFIED_FINANCIALS(15, "Diversified Financials"), INSURANCE(16, "Insurance"), SOFTWARE_SERVICES(17, "Software & Services"),
    TELECOMMUNICATION_SERVICES(18, "Telecommunication Service"), UTILITIES(19, "Utilities"), REAL_ESTATE_MANAGEMENT_DEVELOPMENT(20, "Real Estate Management & Development");

    private final int id;
    private final String description;

    SectorType(int id, String description) {
        this.id = id;
        this.description = description;
    }

    private static final Map<Integer, SectorType> BY_ID =
            Arrays.stream(values())
                    .collect(Collectors.toMap(
                            SectorType::getId,
                            e -> e));

    public static SectorType fromId(int id){
        return BY_ID.get(id);
    }

    public static List<SectorTypeDto> getAll() {
        return Arrays.stream(values())
                .map(e -> new SectorTypeDto(
                        e.getId(),
                        e.getDescription()
                ))
                .toList();
    }
}
