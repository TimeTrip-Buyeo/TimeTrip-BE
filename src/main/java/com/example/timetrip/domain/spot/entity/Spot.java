package com.example.timetrip.domain.spot.entity;

import jakarta.persistence.*;
import lombok.*;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.PrecisionModel;

@Entity
@Table(name = "SPOT")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Spot {

    private static final GeometryFactory GEOMETRY_FACTORY = new GeometryFactory(new PrecisionModel(), 4326);

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nameKo;

    @Column(length = 100)
    private String nameEn;

    @Column(length = 100)
    private String nameJp;

    @Column(length = 100)
    private String nameZh;

    // PostGIS geometry(Point,4326). JTS 좌표 순서 관례상 x=경도, y=위도로 저장한다.
    @Column(nullable = false, columnDefinition = "geometry(Point,4326)")
    private Point location;

    @Column(nullable = false)
    private String address;

    @Column(length = 500)
    private String thumbnailUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private SpotType spotType;

    public Double getLatitude() {
        return location.getY();
    }

    public Double getLongitude() {
        return location.getX();
    }

    public static Point toPoint(double latitude, double longitude) {
        return GEOMETRY_FACTORY.createPoint(new Coordinate(longitude, latitude));
    }

    public enum SpotType {
        MAIN, TOUR
    }
}
