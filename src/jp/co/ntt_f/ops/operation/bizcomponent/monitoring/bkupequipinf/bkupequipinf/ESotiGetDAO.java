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
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.monitoring.bkupequipinfo.bkupequipinfo.BkupEquipInfoRsltMsgHeaderBO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;

/**
 * <p>[概 要] 監視装置取得永続化クラスです。</p>
 * <p>[詳 細] 監視装置取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class ESotiGetDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ESotiGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視装置取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * エラーメッセージＩＤ（パラメータの設定誤り）です。
     */
    private static final String PARAM_ERROR_LOG = "LZ00111";

    /**
     * 画面で設定する配色フラグ値です。
     */
    private static final String COLOR = "SOTI";

    /**
     * パラメータの設定誤りの時のメインの変数名です。
     */
    private static final String SOTI_ID_NM = "BEInfoSrchSotiIdBO#getSotiIdNm";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "ESotiGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " NVL(E_STFOOR.A_FLOOR_NM, '" // 設置フロア名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10)
        + "')"
        + " ,E_SOTI.A_KIKI_CD" // 機器品名ＣＤ
        + " ,E_SOTI.A_SOT_NM1" // 監視装置名称（共有）
        + " ,NVL(E_SOTI.A_SOT_NM2,'" // 監視装置名称（個別）
        + PaddingCharConstants.DOUBLE_HYPHEN
        + "')"
        + " ,E_SOTI.A_GOKI" // 号器
        + " ,E_KIKIBILL.A_BLRANK_CD" // ビルランクＣＤ
        + " ,NVL(E_KIKIBILL.A_BILL_NM,'" // ビル名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 24)
        + "')"
        + " ,E_KIKIBILL.A_SISNKAI_CD " // 資産管理会社ＣＤ
        + " ,NVL(E_SISNKAI.A_SISNKAI_NM,'" // 資産管理会社名称（設備）
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40)
        + "') "
        + " ,NVL(E_SOTI.A_SOTI_ID,'" + PaddingCharConstants.DOUBLE_QUEST + "') " // 監視装置ＩＤ
        + " ,E_SOTI.A_BILL_ID " // ビルＩＤ
        + " FROM (((E_SOTI LEFT OUTER JOIN E_STFOOR" // FROM句 エンティティ名：監視装置 En ,設置フロア En
        + " ON E_SOTI.A_FLOOR_CD = E_STFOOR.A_FLOOR_CD )" // 設置フロアCD
        + " LEFT OUTER JOIN E_KIKIBILL " // エンティティ名：ビル En
        + " ON E_SOTI.A_BILL_ID = E_KIKIBILL.A_BILL_ID" // ビルＩＤ
        + " AND E_SOTI.A_GENYOU_FLG = E_KIKIBILL.A_GENYOU_FLG) " // 現用フラグ
        + " LEFT OUTER JOIN E_SISNKAI" // エンティティ名：資産管理会社 En
        + " ON E_SOTI.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD" // 資産管理会社ＣＤ
        + " AND E_SOTI.A_GENYOU_FLG = E_SISNKAI.A_GENYOU_FLG)"; // 現用フラグ

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ESotiGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ESotiGetDAO() {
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

        if (MHH.isDebug()) {
            MHH.debug("装置取得処理実行:SotiIdNm = " + beInfoReqBO.getSotiIdNm()); // 取得条件
        }
        StringBuffer sbSql = new StringBuffer(SELECT_SQL);

        // WHERE句
        switch (beInfoReqBO.getSotiIdNm()) {
            case BEInfoSrchSotiIdBO.XFER_NUM:
                sbSql.append(" WHERE E_SOTI.A_XFER_ID = ? "); // 装置転送情報の場合
                sbSql.append(" AND E_SOTI.A_XFERUNIT_ID IS NULL "); // 装置転送情報ユニット項目がNULL
                if (MHH.isDebug()) {
                    MHH.debug("装置取得処理実行:装置転送情報:A_XFER_ID:soti_id = " + sotiId);
                }
                break;
            case BEInfoSrchSotiIdBO.XFERUNIT_NUM:
                sbSql.append(" WHERE E_SOTI.A_XFERUNIT_ID = ? "); // 装置転送情報ユニットの場合
                if (MHH.isDebug()) {
                    MHH.debug("装置取得処理実行:装置転送情報ユニット:A_XFERUNIT_ID:soti_id = " + sotiId);
                }
                break;
            case BEInfoSrchSotiIdBO.SNMP_NUM:
                sbSql.append(" WHERE E_SOTI.A_SOTI_ID = ? "); // SNMPの場合
                if (MHH.isDebug()) {
                    MHH.debug("装置取得処理実行:SNMP:A_SOTI_ID:soti_id = " + sotiId);
                }
                break;
            default:
                if (MHH.isDebug()) {
                    MHH.debug("装置取得処理実行:switch case：default IN:Error");
                }
                // 指定範囲外なのでエラーとして返す
                // 本来ならこのコードに到達することはありえないのでSQLStateは指定しない
                // ガードのためにコーディング
                String [] strErrMessageValues = new String[2];
                strErrMessageValues[0] = SOTI_ID_NM;
                strErrMessageValues[1] = String.valueOf(beInfoReqBO.getSotiIdNm());
                SQLException sqlEx = new SQLException("パラメータエラー:switch case：default IN:Error");
                writeErrorLog(beInfoReqBO.getUserId(), strErrMessageValues, sqlEx);
                throw sqlEx;
        }
        sbSql.append(" AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON); // 現用フラグ
        sbSql.append(" ORDER BY E_SOTI.A_BILL_ID, E_SOTI.A_FLOOR_CD, E_SOTI.A_KIKI_CD"); // ソートビルID、フロアID、機器品名ＣＤ
        sbSql.append(", E_SOTI.A_SOT_NM2, E_SOTI.A_GOKI"); // 監視装置名称（個別）、号器

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 結果格納用Collection
        List list = new ArrayList();

        try {
            if (MHH.isDebug()) {
                MHH.debug("KEY: " + sotiId);
            }

            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(sbSql.toString());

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
                if (rs.getBigDecimal(2) == null) {
                    rsltHeaderBO.setKikiCd(StringUtil.rightPadding(
                            PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 20));
                } else {
                    rsltHeaderBO.setKikiCd(Integer.toString((rs.getBigDecimal(2)).intValue()));
                }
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
                rsltHeaderBO.setColorFlag(COLOR);
                rsltHeaderBO.setKeySotiId(rs.getString(10));
                rsltHeaderBO.setBillId(rs.getString(11));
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
            MHH.debug("XferGetDAO.select success:");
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

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param strErrMessageValues エラーメッセージのプレースホルダに埋め込む値
     * @param e エラーログの出力原因となった例外
     */
    private void writeErrorLog(String userId,
            String [] strErrMessageValues,
            Exception e) {
        // ログ出力
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageValues(strErrMessageValues);
        logHelper.setMessageId(PARAM_ERROR_LOG);
        logHelper.writeLog();
    }

}

/*
 * $Log: ESotiGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
