package jp.co.ntt_f.ops.common.bizcomponent.data;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] スキーマ名格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public abstract class AbstractSchemaBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractSchemaBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストへ設定する際に指定するキーです。
     */
    public static final String PARAM_KEY = "SCHEMA_BO_KEY";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AbstractSchemaBO.class);

    /**
     * WK・差分テーブルのスキーマ名(東)です。
     */
    private final String wkSchemaEast = AdhocConfigMap.get(AdhocConfigMapKeys.DATA_SAKUSEI_WKSCHEMA_EAST);

    /**
     * WK・差分テーブルのスキーマ名(西)です。
     */
    private final String wkSchemaWest = AdhocConfigMap.get(AdhocConfigMapKeys.DATA_SAKUSEI_WKSCHEMA_WEST);

    /**
     * 設備監視のスキーマ名(東)です。
     */
    private final String kanshiSchemaEast = AdhocConfigMap.get(AdhocConfigMapKeys.DATA_SAKUSEI_KANSHISCHEMA_EAST);

    /**
     * 設備監視のスキーマ名(西)です。
     */
    private final String kanshiSchemaWest = AdhocConfigMap.get(AdhocConfigMapKeys.DATA_SAKUSEI_KANSHISCHEMA_WEST);

    /**
     * 東西OPC識別CD です。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * WK・差分テーブルのスキーマ名です。
     */
    private String wkSchemaNm;

    /**
     * 設備監視のスキーマ名です。
     */
    private String kanshiSchemaNm;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    protected AbstractSchemaBO(int newOpcSbtCd) {
        setOpcSbtCd(newOpcSbtCd);
    }

    /**
     * <p>[概 要] 東西OPC識別CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別C
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    private void setOpcSbtCd(int newOpcSbtCd) {

        if (newOpcSbtCd == OpsSbtCdConstants.EAST) {
            wkSchemaNm = wkSchemaEast;
            kanshiSchemaNm = kanshiSchemaEast;
        } else if (newOpcSbtCd == OpsSbtCdConstants.WEST) {
            wkSchemaNm = wkSchemaWest;
            kanshiSchemaNm = kanshiSchemaWest;
        } else {
            if (MHH.isDebug()) {
                MHH.debug("■想定外！スキーマ名の取得失敗■opcSbtCd = " + newOpcSbtCd);
            }
        }
        opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] WK・差分テーブルのスキーマ名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return WK・差分テーブルのスキーマ名
     */
    public String getWkSchemaNm() {
        return wkSchemaNm;
    }

    /**
     * <p>[概 要] 設備監視のスキーマ名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備監視のスキーマ名
     */
    public String getKanshiSchemaNm() {
        return kanshiSchemaNm;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append("opcSbtCd = ").append(opcSbtCd);
        sb.append(", wkSchemaNm = ").append(wkSchemaNm);
        sb.append(", kanshiSchemaNm = ").append(kanshiSchemaNm);
        return sb.toString();
    }

}

/*
 * $Log: AbstractSchemaBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
