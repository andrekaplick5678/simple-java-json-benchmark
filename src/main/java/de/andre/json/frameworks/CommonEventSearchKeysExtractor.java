package de.andre.json.frameworks;

import java.util.Set;

public interface CommonEventSearchKeysExtractor {

  Set<String> INDEXED_FIELD_NAMES = Set.of(
      "partnerVariationId",
      "packageId",
      "warehouseFulfillmentOrderId",
      "warehouseFulfillmentOrderID",
      "salesOrderPositionItemId",
      "salesOrderId",
      "positionItemId",
      "sequenceKey",
      "transferOrderId",
      "b2bOutboundId",
      "b2bOrderId",
      "biuniqueArticleId",
      "biUniqueArticleId",
      "fulfillmentOrderItemId",
      "fulfillmentOrderPositionItemId",
      "fulfillmentProcessingRequestId",
      "procurementRequestId"
  );
  Set<String> INDEXED_PATHS = Set.of(
      ".entity.positions.salesOrderPositionItems.id",
      ".salesOrderPositionItems.id"
  );

  Set<String> extractKeysFromJson(byte[] json);
}
