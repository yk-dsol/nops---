package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.bkupequipinf.bkupequipinf;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.monitoring.bkupequipinfo.bkupequipinfo.BkupEquipInfoRsltMsgHeaderBO;

/**
 * <p>[概 要] 情報転送装置ユニット取得永続化クラスです。</p>
 * <p>[詳 細] 情報転送装置ユニット取時に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class XferUnitGetDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: XferUnitGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置ユニット取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 画面で設定する配色フラグ値です。
     */
    private static final String COLOR = "XFER";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "XferUnitGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " NVL(E_STFOOR.A_FLOOR_NM, '" // 設置フロア名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10)
        + "')"
        + " ,E_XFERUNIT.A_KIKI_CD" // 機器品名ＣＤ
        + " ,E_XFERUNIT.A_XFERUNIT_CNM" // 情報転送装置ユニット名称（共有）
        + " ,NVL(E_XFERUNIT.A_XFERUNIT_KNM,'" // 情報転送装置ユニット名称（個別）
        + PaddingCharConstants.DOUBLE_HYPHEN
        + "')"
        + " ,E_XFERUNIT.A_GOKI" // 号器
        + " ,E_KIKIBILL.A_BLRANK_CD" // ビルランクＣＤ
        + " ,NVL(E_KIKIBILL.A_BILL_NM, '" // ビル名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 24)
        + "')"
        + " ,E_KIKIBILL.A_SISNKAI_CD" // 資産管理会社ＣＤ
        + " ,NVL(E_SISNKAI.A_SISNKAI_NM, '" // 資産管理会社名称（設備）
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40)
        + "')"
        + " ,E_XFERUNIT.A_XFERUNIT_ID" // 情報転送装置ユニットＩＤ
        + " ,NVL(E_XFERUNIT.A_XFERUNIT_ID,'" + PaddingCharConstants.DOUBLE_QUEST + "') " // 情報転送装置ユニットＩＤ
        + " ,E_XFERUNIT.A_BILL_ID " // ビルＩＤ
        + " FROM (((E_XFERUNIT LEFT OUTER JOIN E_STFOOR" // FROM句 エンティティ名：情報転送装置ユニット En ,設置フロア En
        + " ON E_XFERUNIT.A_FLOOR_CD = E_STFOOR.A_FLOOR_CD )" // 設置フロアCD
        + " LEFT OUTER JOIN E_KIKIBILL" // エンティティ名：ビル En
        + " ON E_XFERUNIT.A_BILL_ID = E_KIKIBILL.A_BILL_ID" // ビルＩＤ
        + " AND E_XFERUNIT.A_GENYOU_FLG = E_KIKIBILL.A_GENYOU_FLG)" // 現用フラグ
        + " LEFT OUTER JOIN E_SISNKAI" // エンティティ名：資産管理会社 En
        + " ON E_XFERUNIT.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD" // 資産管理会社ＣＤ
        + " AND E_XFERUNIT.A_GENYOU_FLG = E_SISNKAI.A_GENYOU_FLG)" // 現用フラグ
        + " WHERE E_XFERUNIT.A_XFER_ID = ?" // WHERE句 情報転送装置
        + " AND E_XFERUNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON // 現用フラグ
        + " ORDER BY E_XFERUNIT.A_BILL_ID, E_XFERUNIT.A_FLOOR_CD, E_XFERUNIT.A_KIKI_CD" // ソートビルID、フロアID、機器品名ＣＤ
        + ", E_XFERUNIT.A_XFERUNIT_KNM, E_XFERUNIT.A_GOKI"; // 情報転送装置ユニット名称（個別）、号器

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(XferUnitGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public XferUnitGetDAO() {
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException SQL異常
     */
    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {

        // 引継ぎ検索条件
        BEInfoSrchSotiIdBO beInfoReqBO = (BEInfoSrchSotiIdBO) bo;
        String sotiId = beInfoReqBO.getSotiId();

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 結果格納用Collection
        List list = new ArrayList();

        try {
            if (MHH.isDebug()) {
                MHH.debug("KEY: " + sotiId);
            }

            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);

            // SQLのパラメータ設定
            pstmt.setString(1, sotiId);

            // 処理実行
            rs = pstmt.executeQuery();

            if (MHH.isDebug()) {
                MHH.debug("executeQuery success:");
            }

            while (rs.next()) {
                // 結果格納用ヘッダクラス
                BkupEquipInfoRsltMsgHeaderBO rsltHeaderBO  = new BkupEquipInfoRsltMsgHeaderBO();
                rsltHeaderBO.setFloorNm(rs.getString(1));
                rsltHeaderBO.setKikiCd(Integer.toString((rs.getBigDecimal(2)).intValue()));
                rsltHeaderBO.setKanniReCnm(rs.getString(3));
                rsltHeaderBO.setKanniReKnm(rs.getString(4));
                rsltHeaderBO.setGoki(Integer.toString((rs.getBigDecimal(5)).intValue()));
                if (rs.getBigDecimal(6) != null) {
                    rsltHeaderBO.setBlRankCd((rs.getBigDecimal(6)).intValue());
                } else {
                    rsltHeaderBO.setBlRankCd(NullValueConstants.INT_NULL);
                }
                rsltHeaderBO.setBillNm(rs.getString(7));
                if (rs.getBigDecimal(8) != null) {
                    rsltHeaderBO.setSisnkaiCd((rs.getBigDecimal(8)).intValue());
                } else {
                    rsltHeaderBO.setSisnkaiCd(NullValueConstants.INT_NULL);
                }
                rsltHeaderBO.setSisnKaiCdSetu(rs.getString(9));
                rsltHeaderBO.setXferUnitId(rs.getString(10));
                rsltHeaderBO.setColorFlag(COLOR);
                rsltHeaderBO.setKeySotiId(rs.getString(11));
                rsltHeaderBO.setBillId(rs.getString(12));
                list.add(rsltHeaderBO);
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(beInfoReqBO.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(beInfoReqBO.getUserId(), e);
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("Last rowCnt: " + list.size());
            MHH.debug("XferUnitGetDAO.select success:");
        }
        return list;
    }


    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(String userId, Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }

}

/*
 * $Log: XferUnitGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
