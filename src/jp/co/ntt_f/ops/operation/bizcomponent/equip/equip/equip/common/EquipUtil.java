package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.util.db.OpcStateManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] データ作成のユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class EquipUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipUtil.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(EquipUtil.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private EquipUtil() {
    }

    /**
     * <p>[概 要] 激甚切替／切戻中かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param opcSbtCd 東西OPC識別CD
     * @return 激甚状態が「切り替え・引き渡し中」または「切り戻し・引き取り中」の場合はtrue、
     *          それ以外の場合はfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static boolean isChangeGekijin(DBConnection conn, int opcSbtCd) throws SQLException {

        // 激甚状態を取得
        int gekijinFlg = OpcStateManager.getGekijinFlg(conn, opcSbtCd);
        if (MHH.isDebug()) {
            MHH.debug("激甚状態：" + gekijinFlg);
        }

        return (gekijinFlg == GekijinFlgConstants.CHANGE_DELIVERY
              || gekijinFlg == GekijinFlgConstants.RETURN_RECEIPT);

    }
}

/*
 * $Log: EquipUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
