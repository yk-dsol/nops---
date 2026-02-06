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
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 資産管理会社取得永続化クラスです。</p>
 * <p>[詳 細] 資産管理会社取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class ESisnKaiGetDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ESisnKaiGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "資産管理会社取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "ESisnKaiGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " DISTINCT "
        + " NVL(A_SISNKAI_NM, '"
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40)
        + "')" // 資産管理会社名称（ビル）
        + " FROM E_SISNKAI"// エンティティ名：資産管理会社
        + " WHERE A_SISNKAI_CD = ?" // 資産管理会社ＣＤ
        + " AND A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;   // 現用フラグ

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ESisnKaiGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ESisnKaiGetDAO() {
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
        BEInfoSrchSisnCdBO beInfoReqBO = (BEInfoSrchSisnCdBO) bo;
        int sisnkaiCd = beInfoReqBO.getSisnkaiCd();

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 結果格納(返信)用Collection
        List list = new ArrayList();

        // 結果格納（DB結果格納）用Collection
        List listdb = new ArrayList();

        try {
            if (MHH.isDebug()) {
                MHH.debug("KEY: " + sisnkaiCd);
            }

            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);

            // SQLのパラメータ設定
            pstmt.setInt(1, sisnkaiCd);

            // 処理実行
            rs = pstmt.executeQuery();

            if (MHH.isDebug()) {
                MHH.debug("executeQuery success:");
            }

            int rowCnt = 0;
            if (rs.next()) {
                BEInfoSrchSisnCdBO beInfoReqBOdbSet = new BEInfoSrchSisnCdBO();
                beInfoReqBOdbSet.setSisnkaiCd(sisnkaiCd);
                beInfoReqBOdbSet.setSisnKaiCdNm(rs.getString(1));
                listdb.add(beInfoReqBOdbSet);
                rowCnt++;
                if (MHH.isDebug()) {
                    MHH.debug("rowCnt: " + rowCnt);
                    MHH.debug("set Data: " + beInfoReqBOdbSet.toString());
                }
            }

            // データがなかった場合の処理
            if (rowCnt < 1) {
                BEInfoSrchSisnCdBO beInfoReqBOdbSet = new BEInfoSrchSisnCdBO();
                beInfoReqBOdbSet.setSisnkaiCd(beInfoReqBO.getSisnkaiCd());
                beInfoReqBOdbSet.setSisnKaiCdNm(StringUtil.rightPadding(
                        PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40));
                listdb.add(beInfoReqBOdbSet);
            }
            if (MHH.isDebug()) {
                MHH.debug("Last rowCnt: " + rowCnt);
            }

            // 結果格納用CollectionにＤＢ検索結果オブジェクトを格納
            list.add(new Integer(rowCnt));
            list.add(listdb);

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
            MHH.debug("ESisnKaiGetDAO.select success:");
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
 * $Log: ESisnKaiGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
