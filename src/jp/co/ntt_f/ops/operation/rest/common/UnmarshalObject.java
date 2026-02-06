package jp.co.ntt_f.ops.operation.rest.common;

import jp.co.ntt_f.ops.operation.rest.common.constants.RestConstants;
import jp.co.ntt_f.ops.operation.rest.exception.RestException;

import java.io.Reader;
import java.io.StringReader;
import javax.ws.rs.core.MediaType;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import javax.xml.transform.stream.StreamSource;

/**
 * <p>[概 要] JSONデータからPOJOクラスに変換するパーサークラス。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, WebLogic 12.2.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * 
 * @author 陳 ろ
 */
public class UnmarshalObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * <p>[概 要] JSONデータからPOJOクラスに変換を行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param inJsonString 変換元のJSONデータ
     * @param clazz 変換先のPOJOクラス
     * @return 変換先のPOJOクラス
     * @throws RestException 変換失敗の場合
     */
    public static <T> T outputPojoFromJsonString(String inJsonString, Class<T> clazz)
            throws RestException {

        T ouputPojo = null;
        try {
            JAXBContext jbContext = JAXBContext.newInstance(clazz);
            Unmarshaller unmarshaller = jbContext.createUnmarshaller();
            unmarshaller.setProperty(RestConstants.MEDIA_TYPE_KEY, MediaType.APPLICATION_JSON);
            unmarshaller.setProperty(RestConstants.ROOT_ELEMENT_KEY, false);
            Reader reader = new StringReader(inJsonString);
            StreamSource json = new StreamSource(reader);
            ouputPojo = (T) unmarshaller.unmarshal(json, clazz).getValue();
        } catch (JAXBException e) {
            throw new RestException(e.getMessage(), e);
        }
        return ouputPojo;
    }
}

/*
 * $Log$
 */