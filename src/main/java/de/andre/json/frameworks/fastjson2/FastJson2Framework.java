package de.andre.json.frameworks.fastjson2;

import com.alibaba.fastjson2.JSON;

public class FastJson2Framework {

  public MolaProductDataDto parseDto(byte[] event) {
    return JSON.parseObject(event, MolaProductDataDto.class);
  }

  public MolaProductDataDto parseDtoFromString(String event) {
    return JSON.parseObject(event, MolaProductDataDto.class);
  }
}
