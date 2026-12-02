package com.escapees.my_room.domain.store.entity;

import com.escapees.my_room.domain.store.enums.StoreStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Builder(access = AccessLevel.PROTECTED)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Table(name = "stores")
public class Store {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long storeId;

    @Column(nullable = false)
    private String storeName;

    @Column
    private String location;

    @Column
    @Enumerated(EnumType.STRING)
    private StoreStatus status;

    public static Store create(String storeName, String location) {
        return Store.builder()
                .storeName(storeName)
                .location(location)
                .status(StoreStatus.ACTIVE)
                .build();
    }
}
