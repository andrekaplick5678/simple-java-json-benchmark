package de.andre.json.frameworks.jackson;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MolaProductDataDto(
    @JsonProperty("eventId")
    String eventId,
    @JsonProperty("deliveryType")
    String deliveryType,
    @JsonProperty("active")
    Boolean active,
    @JsonProperty("onlineRelevance")
    Boolean onlineRelevance,
    @JsonProperty("partnerVariationId")
    String partnerVariationId,
    @JsonProperty("lastModified")
    String lastModified,
    @JsonProperty("articleNumber")
    Integer articleNumber,
    @JsonProperty("itemOptionWarehouseNumber")
    Integer itemOptionWarehouseNumber,
    @JsonProperty("partnerId")
    Long partnerId,
    @JsonProperty("itemShortDescription")
    String itemShortDescription,
    @JsonProperty("colorShort")
    String colorShort,
    @JsonProperty("inlyingCarton")
    Integer inlyingCarton,
    @JsonProperty("whProductType")
    Integer whProductType,
    @JsonProperty("stockInventoryType")
    Integer stockInventoryType,
    @JsonProperty("tombstone")
    Boolean tombstone,
    @JsonProperty("dangerousGoods")
    MolaDangerousGoodsDto molaDangerousGoodsDto,
    @JsonProperty("packing")
    MolaPackingDto molaPackingDto
) {

  @JsonIgnoreProperties(ignoreUnknown = true)
  public record MolaDangerousGoodsDto(
      @JsonProperty("dangerousGoodsTypeExtended")
      String dangerousGoodsTypeExtended
  ) {

  }


  @JsonIgnoreProperties(ignoreUnknown = true)
  public record MolaPackingDto(
      @JsonProperty("units")
      List<MolaPackingUnitDto> packingUnitDtos
  ) {

  }

  @JsonIgnoreProperties(ignoreUnknown = true)
  public record MolaPackingUnitDto(
      @JsonProperty("index")
      Integer index,
      @JsonProperty("length")
      Integer length,
      @JsonProperty("width")
      Integer width,
      @JsonProperty("height")
      Integer height,
      @JsonProperty("volume")
      Integer volume,
      @JsonProperty("weight")
      Integer weight,
      @JsonProperty("packageId")
      String packageId,
      @JsonProperty("accuracy")
      String accuracy
  ) {

  }

}