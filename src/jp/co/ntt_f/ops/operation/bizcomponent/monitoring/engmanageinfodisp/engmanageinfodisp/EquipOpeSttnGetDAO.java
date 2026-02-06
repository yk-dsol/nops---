package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.engmanageinfodisp.engmanageinfodisp;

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
import jp.co.ntt_f.ops.common.constants.EngBatSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.monitoring.engmanageinfodisp.engmanageinfodisp.EngEquipInfoBO;

/**
 * <p>[概 要] 設備運転取得永続化クラスです。</p>
 * <p>[詳 細] 設備運転取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class EquipOpeSttnGetDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipOpeSttnGetDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備運転取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "EquipOpeSttnGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + "  E_UNTEN_TM.A_SOUCHI_COND" // 装置状態
        + " ,TO_CHAR(E_UNTEN_TM.A_UNTEN_DT,'yyyymmddhh24miss')" // 運転可能日時
        + " ,E_UNTEN_TM.A_UNTEN_IM_TM" //運転可能初期時間（分）
        + " ,E_SOTI.A_SOT_NM1" // 監視装置名称（共有）
        + " ,NVL(E_SOTI.A_SOT_NM2,'" // 監視装置名称（個別）
        + PaddingCharConstants.DOUBLE_HYPHEN
        + "')"
        + " ,E_SOTI.A_SISNKAI_CD" // 資産管理会社CD
        + " ,E_UNTEN_TM.A_SOTI_ID" // 監視装置ＩＤ
        + " ,NVL(E_STFOOR.A_FLOOR_NM, '" // 設置フロア名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10)
        + "')"
        + " ,NVL(E_SOTI.A_GOKI,'" // 号器
        + NullValueConstants.INT_NULL
        + "')"
        + " FROM ((E_UNTEN_TM LEFT OUTER JOIN E_SOTI" // エンティティ名：設備運転状態 En　監視装置 En
        + " ON E_UNTEN_TM.A_SOTI_ID = E_SOTI.A_SOTI_ID )" // 監視装置ＩＤ
        + " LEFT OUTER JOIN E_STFOOR" // エンティティ名：設置フロア En
        + " ON E_SOTI.A_FLOOR_CD = E_STFOOR.A_FLOOR_CD )" // 設置フロアＣＤ
        + " WHERE E_UNTEN_TM.A_BILL_ID = ?" // ビルＩＤ
        + " AND E_UNTEN_TM.A_ENGBATSBT_CD = '" + EngBatSbtCdConstants.ENGINE + "'"  // エンジン・蓄電池ＣＤ
        + " AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON // 現用フラグ
        + " ORDER BY E_SOTI.A_KIKI_CD, E_SOTI.A_SOT_NM2, E_SOTI.A_GOKI"; // 監視装置 En 機器品名ＣＤ 監視装置名称（個別） 号器

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EquipOpeSttnGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipOpeSttnGetDAO() {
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
        InfoSrchBillIdBO beInfoReqBO = (InfoSrchBillIdBO) bo;
        String billId = beInfoReqBO.getBillId();

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 結果格納(返信)用Collection
        List list = new ArrayList();

        try {
            if (MHH.isDebug()) {
                MHH.debug("KEY: " + billId);
            }

            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);

            // SQLのパラメータ設定
            pstmt.setString(1, billId);

            // 処理実行
            rs = pstmt.executeQuery();

            if (MHH.isDebug()) {
                MHH.debug("executeQuery success:");
            }

            while (rs.next()) {
                EngEquipInfoBO beInfoReqBOdbSet = new EngEquipInfoBO();
                if (rs.getBigDecimal(1) != null) {
                    beInfoReqBOdbSet.setIEquipStat((rs.getBigDecimal(1)).intValue());
                } else {
                    beInfoReqBOdbSet.setIEquipStat(NullValueConstants.INT_NULL);
                }
                beInfoReqBOdbSet.setDtOpeEnableDate(rs.getString(2));
                if (rs.getBigDecimal(3) != null) {
                    beInfoReqBOdbSet.setIOpeEnableInitTime((rs.getBigDecimal(3)).intValue());
                } else {
                    beInfoReqBOdbSet.setIOpeEnableInitTime(NullValueConstants.INT_NULL);
                }
                beInfoReqBOdbSet.setKanniReCnm(rs.getString(4));
                beInfoReqBOdbSet.setKanniReKnm(rs.getString(5));
                if (rs.getBigDecimal(6) != null) {
                    beInfoReqBOdbSet.setSisnkaiCd((rs.getBigDecimal(6)).intValue());
                } else {
                    beInfoReqBOdbSet.setSisnkaiCd(NullValueConstants.INT_NULL);
                }
                beInfoReqBOdbSet.setSotiId(rs.getString(7));
                beInfoReqBOdbSet.setFloorNm(rs.getString(8));
                if (rs.getBigDecimal(9).intValue() != NullValueConstants.INT_NULL) {
                    beInfoReqBOdbSet.setGoki(String.valueOf(rs.getBigDecimal(9).intValue()));
                } else {
                    beInfoReqBOdbSet.setGoki(
                            StringUtil.rightPadding(
                                    PaddingCharConstants.SINGLE_QUEST,
                                    PaddingCharConstants.SINGLE_QUEST,
                                    4));
                }
                // 結果格納用CollectionにＤＢ検索結果オブジェクトを格納
                list.add(beInfoReqBOdbSet);
                if (MHH.isDebug()) {
                    MHH.debug("set Data: " + beInfoReqBOdbSet.toString());
                }
            }
            if (MHH.isDebug()) {
                MHH.debug("Last rowCnt: " + list.size());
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
            MHH.debug("EquipOpeSttnGetDAO.select success:");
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
 * $Log: EquipOpeSttnGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
