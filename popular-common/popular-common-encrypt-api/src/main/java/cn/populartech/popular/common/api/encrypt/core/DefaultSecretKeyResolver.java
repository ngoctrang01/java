package cn.populartech.popular.common.api.encrypt.core;

import cn.populartech.popular.common.api.encrypt.config.ApiEncryptProperties;
import cn.populartech.popular.common.api.encrypt.enums.EncryptType;
import lombok.RequiredArgsConstructor;

import javax.servlet.http.HttpServletRequest;

/**
 * 默认的密钥处理器
 *
 * @author L.cm
 */
@RequiredArgsConstructor
public class DefaultSecretKeyResolver implements ISecretKeyResolver {

    private final ApiEncryptProperties properties;

    @Override
    public String getSecretKey(HttpServletRequest request, EncryptType encryptType) {
        if (encryptType == EncryptType.SM4) {
            return properties.getSm4Key();
        } else if (encryptType == EncryptType.DES) {
            return properties.getDesKey();
        } else if (encryptType == EncryptType.RSA) {
            return properties.getRsaPrivateKey();
        } else {
            return properties.getAesKey();
        }
    }


}
