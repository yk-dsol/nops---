package jp.co.ntt_f.ops.common.bizcomponent.data;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] スキーマ名管理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class SchemaManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SchemaManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static SchemaManager instance = new SchemaManager();

    /**
     * 東スキーマ名格納オブジェクトです。
     */
    private static AbstractSchemaBO schemaEastBO = SchemaEastBO.getInstance();

    /**
     * 西スキーマ名格納オブジェクトです。
     */
    private static AbstractSchemaBO schemaWestBO = SchemaWestBO.getInstance();

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SchemaManager.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SchemaManager() {
    }

    /**
     * <p>[概 要] SchemaManager インスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static SchemaManager getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] スキーマ名格納オブジェクトを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     * @return スキーマ名格納オブジェクト
     */
    public AbstractSchemaBO getSchemaBO(int newOpcSbtCd) {

        if (newOpcSbtCd == OpsSbtCdConstants.EAST) {
            return schemaEastBO;
        } else if (newOpcSbtCd == OpsSbtCdConstants.WEST) {
            return schemaWestBO;
        } else {
            if (MHH.isDebug()) {
                MHH.debug("■想定外！スキーマ名格納オブジェクトの取得失敗■opcSbtCd = " + newOpcSbtCd);
            }
        }
        return null;
    }
}

/*
 * $Log: SchemaManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
