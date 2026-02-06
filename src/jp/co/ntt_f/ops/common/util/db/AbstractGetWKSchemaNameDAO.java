package jp.co.ntt_f.ops.common.util.db;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.IGetWKSchemaName;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.DataCreateConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] WK差分スキーマ名を取得し、更新機能を提供する<br>
 *           抽象データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/06/14 III-V1-5-1 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ 初版
 */
public abstract class AbstractGetWKSchemaNameDAO implements IGetWKSchemaName {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AbstractGetWKSchemaNameDAO.class);

    /**
     * WK差分スキーマ名です。
     */
    protected String wkSchemaNm = "scott";

    /**
     * <p>[概 要] スキーマ名取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     */
    public void getWKSchemaName(DBConnection conn) {
        String schemaName = conn.getSchema();
        if ((DataCreateConstants.KANSHI_EAST_SCHEMA_NM).equals(schemaName)) {
            wkSchemaNm = AdhocConfigMap.get("DATA_SAKUSEI_WKSCHEMA_EAST");
        } else if ((DataCreateConstants.KANSHI_WEST_SCHEMA_NM).equals(schemaName)) {
            wkSchemaNm = AdhocConfigMap.get("DATA_SAKUSEI_WKSCHEMA_WEST");
        } else {
            if (MHH.isDebug()) {
                MHH.debug("■想定外！スキーマ名の取得失敗■schemaName = " + schemaName);
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("◇WK・差分テーブルのスキーマ名◇WK_SCHEMA_NM = " + wkSchemaNm);
        }
    }

}

/*
 * $Log$
 */
