package de.andre.json.frameworks.fastjson2;

import com.alibaba.fastjson2.annotation.JSONField;
import java.util.List;

public record MolaProductDataDto(
    @JSONField(name = "eventId")
    String eventId,
    @JSONField(name = "deliveryType")
    String deliveryType,
    @JSONField(name = "active")
    Boolean active,
    @JSONField(name = "onlineRelevance")
    Boolean onlineRelevance,
    @JSONField(name = "partnerVariationId")
    String partnerVariationId,
    @JSONField(name = "lastModified")
    String lastModified,
    @JSONField(name = "articleNumber")
    Integer articleNumber,
    @JSONField(name = "itemOptionWarehouseNumber")
    Integer itemOptionWarehouseNumber,
    @JSONField(name = "partnerId")
    Long partnerId,
    @JSONField(name = "itemShortDescription")
    String itemShortDescription,
    @JSONField(name = "colorShort")
    String colorShort,
    @JSONField(name = "inlyingCarton")
    Integer inlyingCarton,
    @JSONField(name = "whProductType")
    Integer whProductType,
    @JSONField(name = "stockInventoryType")
    Integer stockInventoryType,
    @JSONField(name = "tombstone")
    Boolean tombstone,
    @JSONField(name = "dangerousGoods")
    MolaDangerousGoodsDto molaDangerousGoodsDto,
    @JSONField(name = "packing")
    MolaPackingDto molaPackingDto
) {

  public record MolaDangerousGoodsDto(
      @JSONField(name = "dangerousGoodsTypeExtended")
      String dangerousGoodsTypeExtended
  ) {

  }


  public record MolaPackingDto(
      @JSONField(name = "units")
      List<MolaPackingUnitDto> packingUnitDtos
  ) {

  }

  public record MolaPackingUnitDto(
      @JSONField(name = "index")
      Integer index,
      @JSONField(name = "length")
      Integer length,
      @JSONField(name = "width")
      Integer width,
      @JSONField(name = "height")
      Integer height,
      @JSONField(name = "volume")
      Integer volume,
      @JSONField(name = "weight")
      Integer weight,
      @JSONField(name = "packageId")
      String packageId,
      @JSONField(name = "accuracy")
      String accuracy
  ) {

  }

}