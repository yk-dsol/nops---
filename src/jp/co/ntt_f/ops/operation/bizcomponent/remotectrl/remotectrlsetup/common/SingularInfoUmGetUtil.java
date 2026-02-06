package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.common;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.TokuiInfoUmConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 特異情報有無を取得するためのユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/10 v3_2-365 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/10 原口 雅則 初版
 */
public final class SingularInfoUmGetUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SingularInfoUmGetUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：特異情報有無取得
     */
    private static final String FUNCTION_NAME = "特異情報有無取得";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(SingularInfoUmGetUtil.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SingularInfoUmGetUtil() {
    }

    /**
     * <p>[概 要] ビル特異情報有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param bo 特異情報有無取得格納クラス
     * @return ビル特異情報有無
     * @throws SQLException ＳＱＬの実行に失敗した場合
     */
    public static int getBillSingularInfoUm(DBConnection conn, SingularInfoUmGetBO bo)
    throws SQLException {

        int result = TokuiInfoUmConstants.NASI;

        // 特異情報有無（ビル）取得
        BillSingularInfoUmGetDAO dao = new BillSingularInfoUmGetDAO(bo.getUserId());
        List list = (List) dao.select(conn, bo);

        if (!list.isEmpty()) {

            SingularInfoUmGetBO resultBO = (SingularInfoUmGetBO) list.get(0);

            if (MHH.isDebug()) {
                MHH.debug("取得件数：" + resultBO.getCount());
            }

            if (resultBO.getCount() > 0) {
                result = TokuiInfoUmConstants.ARI;
            }
        }

        return result;
    }

    /**
     * <p>[概 要] 設備特異情報有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param bo 特異情報有無取得格納クラス
     * @return 設備特異情報有無
     * @throws SQLException ＳＱＬの実行に失敗した場合
     */
    public static int getEquipSingularInfoUm(DBConnection conn, SingularInfoUmGetBO bo)
    throws SQLException {

        int result = TokuiInfoUmConstants.NASI;

        // 特異情報有無（設備）取得
        EquipSingularInfoUmGetDAO dao = new EquipSingularInfoUmGetDAO(bo.getUserId());
        List list = (List) dao.select(conn, bo);

        if (!list.isEmpty()) {

            SingularInfoUmGetBO resultBO = (SingularInfoUmGetBO) list.get(0);

            if (MHH.isDebug()) {
                MHH.debug("取得件数：" + resultBO.getCount());
            }

            if (resultBO.getCount() > 0) {
                result = TokuiInfoUmConstants.ARI;
            }
        }

        return result;
    }
}

/*
 * $Log: SingularInfoUmGetUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
