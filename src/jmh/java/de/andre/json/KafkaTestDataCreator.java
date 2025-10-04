package de.andre.json;

import de.andre.kafka.ConsumerRecord;
import de.andre.kafka.Headers;
import de.andre.kafka.Headers.Header;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

public class KafkaTestDataCreator {

  public ConsumerRecord consumerRecord() {
    return new ConsumerRecord(
        "item-data",
        1,
        header(),
        jsonBytes()
    );
  }

  private Headers header() {
    return new Headers(List.of(
        Header.of("ce_type", "item.create"),
        Header.of("ce_time", OffsetDateTime.now().format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)),
        Header.of("foo", new byte[]{34, 45, 45, 65, 43})
    ));
  }

  private byte[] jsonBytes() {
    return jsonText().getBytes(StandardCharsets.UTF_8);
  }

  private String jsonText() {
    return """
        {"version":"1.49","source":"LDH","type":"ITEM","logisticType":"PARCEL","active":true,"articlePartnerActivated":true,"logisticLifeCycle":"STORABLE","lifeCycle":{"logisticLifeCycle":"STORABLE"},"variationId":"1773919174","partnerVariationId":"37fe1124-ecc3-5d03-9d9d-31b155627281","sku":"8856da14-b83b-48d6-938c-f23c2488a3bd","itemOptionCommKey":1773919174,"itemOptionEffortCommKey":2009947152,"companyId":"OTTO_GERMANY","partnerId":1000000,"productId":"27e4fb18-8c9a-4380-8033-97629442a691","articleNumber":25356347,"itemOptionWarehouseNumber":42,"season":152,"itemShortDescription":"Skihose,new-magenta","colorShort":"new-magenta","retailPrice":11299,"stockUnit":0,"volumeClass":2,"returnSortCode":81,"onlineRelevance":true,"warehouseId":3,"inlyingCarton":0,"whProductType":1,"temptsTheft":false,"businessProcessOwnerCode":4,"buyingGroupCode":66,"merchandiseGroupCode":2,"publicationCode":5,"productControlGroup":49,"stockInventoryType":1,"companyOrigin":"OTTO_GERMANY","deliveryBlockType":9,"returnCheckStrategy":0,"reconditionCode":6,"assortmentCode":204,"merchandiseStyleCode":"18756_1508771","deliveryModel":"WAREHOUSE_PARCEL_SHIPMENT","deliveryModelExtended":"WAREHOUSE_PARCEL_SHIPMENT","supplierId":18756,"supplierActive":true,"returnsReuseIndicator":"4","ownership":0,"ownershipExtended":0,"stateOrderSystemCode":4,"disposalCode":0,"itemSizeLogistic":"42","itemFullDescription":"Jack Wolfskin Skihose ALPSPITZE TOUR PANTS W","partsCount":1,"businessModel":{"model":"OSS_INTEGRATION","group":"WHOLESALE","version":"V2"},"retailer":{"id":1000000,"name":"OTTO"},"eanList":["4064993886207"],"brand":"Jack Wolfskin","brandType":"Fremdmarke","brandId":"CP0W7H0E","itemCommKey":1773919156,"deliveryType":"PARCEL","promotionNumber":"99","brandCommKey":"553701966","packing":{"count":1,"volumeTotal":1600,"autoSorting":true,"autoSortingTypes":[{"type":"BEUMER_BIG_POCKET_AUTO","capable":true},{"type":"BEUMER_BIG_POCKET_MANUAL","capable":true}],"units":[{"packageId":"2f1661f5-7d20-35db-96f7-14fff23c7539","index":1,"weight":400,"volume":1600,"length":30,"width":277,"height":187,"accuracy":"EXACT"}]},"capabilities":{"carriers":[{"carrierCode":"HERMES","parcelShopAbility":true}],"availableCarriers":[{"carrierCode":"MONDIAL"},{"carrierCode":"COLLISSIMO"},{"carrierCode":"DHL"},{"carrierCode":"POSTCH"},{"carrierCode":"HERMESUK"},{"carrierCode":"POSTNL"},{"carrierCode":"HERMESAT"},{"carrierCode":"HERMES","parcelShopAbility":true}],"warehouses":[{"warehouseName":"SUEDHAFEN","storageType":["loose storage","pallet storage"]}]},"productStructure":{"productDomain":"Bekleidung","productLifeDomain":"Sport & Freizeit","productBaseClass":"Hosen","productType":"Skihose"},"lastModified":"2025-10-01T15:16:20.625Z","dangerousGoods":{},"imageUrl":["https://bg.prod.contentfac2ry.services/3fd99e00-dfb0-54aa-b097-0abf73060994?nonce=f45045b32d999530e23c9bc2aa1370c2c1b49c867f1edb8dc1df2ce58dfa5257","https://bg.prod.contentfac2ry.services/e977174b-f9d0-5846-b21f-9f28e8618711?nonce=4bbf50ed92d41a7884e030beaee3feb6a7eff896cf48ac47ba295c0ab291bd9e","https://bg.prod.contentfac2ry.services/847d2076-1d15-51cb-8838-0fafccc20c6d?nonce=68cc03655663f6cca472cce61f60f451c8c13b2d731ad1959839dadab569f3df","https://bg.prod.contentfac2ry.services/5ce0abb7-1adc-583f-a6f0-e68bbce4c07e?nonce=18e44bc7bbdfffdbe99d10cc25353ccb2580db59ae9433dc1a709e3fc0c4d555","https://bg.prod.contentfac2ry.services/1ffa397d-5f24-5706-839f-dde37b0a45d6?nonce=82eace917903d7a0c6bdf9e0479cd90f0c6eef3de3912b5f222d7085d31843e8","https://bg.prod.contentfac2ry.services/d16d024b-172e-500e-967f-d8915fe7cc4d?nonce=327b474d05d781fca0977fc900964544d60bb7e9323a2154f144593624e0a1ec","https://bg.prod.contentfac2ry.services/1f641e75-7952-5a46-9a13-bcf619bf26e3?nonce=6278676543f3a7610c1d307e0a8eff6a0438adc92b40df322310e8f38567665c"],"repairServiceType":35,"sellingPoints":["2 Hüfttaschen, Handytasche","Gamaschen","Leichte, elastische Skitourenhose","Seitliche Reißverschlüsse an den Oberschenkeln","Vorgeformte Knie"],"itemMaterialDescription":"Die ALPSPITZE TOUR PANTS ist eine klassische Softshell-Touringhose mit den passenden Extras für jedes Abenteuer. Sie besteht aus TEXASHIELD CORE STRETCH WOOL BLEND für ein kuschelweiches Tragegefühl und bietet einen Stretchanteil sowie den nötigen Wetterschutz, um leichten Niederschlag und Wind fernzuhalten. Über die Belüftungsöffnungen mit Reißverschluss an den Oberschenkeln kannst du überschüssige Wärme ableiten.","ageGroup":"Erwachsene","itemCharacteristicsHtml":"<table class=\\"dv_characteristicsTable\\"><tr><td class=\\"left\\"><span>Materialzusammensetzung</span></td><td>1. OBERSTOFF 87% POLYESTER, 13% ELASTHAN 1.KONTRAST 90% POLYAMID, 10% ELASTHAN 2.KONTRAST 100% POLYAMID 1.FUTTER 100% POLYESTER 2.FUTTER 75% POLYAMID, 25% ELASTHAN</td></tr><tr><td class=\\"left\\"><span>Materialeigenschaften</span></td><td>atmungsaktiv, elastisch, wasserabweisend, winddicht</td></tr><tr><td class=\\"left\\"><span>Pflegehinweise</span></td><td>Maschinenwäsche</td></tr><tr><td class=\\"left\\"><span>Größe</span></td><td>42</td></tr><tr><td class=\\"left\\"><span>Farbe</span></td><td>new-magenta</td></tr></table>","itemCharacteristics":[{"name":"Ausgabe Größentyp","values":["Normalgrößen"]},{"name":"Materialzusammensetzung","values":["1. OBERSTOFF 87% POLYESTER, 13% ELASTHAN 1.KONTRAST 90% POLYAMID, 10% ELASTHAN 2.KONTRAST 100% POLYAMID 1.FUTTER 100% POLYESTER 2.FUTTER 75% POLYAMID, 25% ELASTHAN"]},{"name":"Materialeigenschaften","values":["atmungsaktiv","elastisch","wasserabweisend","winddicht"]},{"name":"Material","values":["Polyester"]},{"name":"Farbe","values":["new-magenta"]},{"name":"Pflegehinweise","values":["Maschinenwäsche"]}],"supplierIndex":1,"qaCheckLevel":0,"supplierItemName":"Skihose,ALPSPITZE TOUR PANTS W","supplierName":"JACK WOLFSKIN Ausruestung fuer","subSupplierNo":0,"merchandiserCode":"001","hsCode":620463189000,"backOrderDispoIndicator":"1","deliveryDesignation":"3","squareMeterFactor":"0","returnsAssortment":"TEXTILE","returnsEvaluationAssortmentId":[1],"packagingInformation":{"packagingType":"NO_PACKAGING"},"countryOfProduction":"KHM","merchandiseStyleCommunicationKey":1773916347,"baseColor":"rosa","storageForm":" ","compItemNo":"40075995293","businessCategory":{"value":"Sports","group":"Fashion & Sports"},"eudrRelevance":"FALSE","europeanEconomicAreaDistributorContacts":[{"city":"***","companyName":"JACK WOLFSKIN Ausrüstung für Draussen GmbH & Co. KGaA","countryCode":"DE","email":"***","postalCode":"65510","street":"***"}]}
        """
        .replace("37fe1124-ecc3-5d03-9d9d-31b155627281", randomUuidString())
        .replace("8856da14-b83b-48d6-938c-f23c2488a3bd", randomUuidString());
  }

  private String randomUuidString() {
    return UUID.randomUUID().toString();
  }
}
