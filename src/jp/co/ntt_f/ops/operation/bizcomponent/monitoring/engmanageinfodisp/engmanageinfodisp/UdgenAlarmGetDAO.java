package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.engmanageinfodisp.engmanageinfodisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
// CWK2-0279 PT2 削除行
//import java.util.Collection;
import java.util.List;
// CWK2-0279 PT2 削除行
//import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// CWK2-0279 PT2 削除開始
//import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CWK2-0279 PT2 削除終了
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.monitoring.engmanageinfodisp.engmanageinfodisp.EngEquipInfoBO;
// CWK2-0279 PT2 追加行
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;

/**
 * <p>[概 要] 発生中警報取得永続化クラスです。</p>
 * <p>[詳 細] 発生中警報取得に利用します。</p>
 * <p>[備 考] このクラスにてデータベースアクセスを行います。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/13 CWK2-0279 PT2 対応。
 *            2007/01/09 v2_2-15 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2006/07/13 原口 雅則 CWK2-0279 PT2 バグ修正
 * @author 2007/01/09 李 可 v2_2-15 変更
 */
// CWK2-0279 PT2 修正開始
//public class UdgenAlarmGetDAO implements ISelectDataAccessObject {
public class UdgenAlarmGetDAO extends AbstractSelectDAO {
//  CWK2-0279 PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UdgenAlarmGetDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中警報取得処理";

    // CWK2-0279 PT2 削除開始
    ///**
    // * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
    // */
    //private static final String RELEASE_ERROR = "LZ00110";
    // CWK2-0279 PT2 削除終了

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "UdgenAlarmGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " DISTINCT "
        + " A_TIKITANSISBT_CD" // 地気端子種別ＣＤ
        // CWK2-0279 PT2 修正開始
        //+ " ,TO_CHAR(A_KHATU_DT, 'MM/DD HH24:MI')" // 警報発生日時
        //v2_2-15 変更行
        //+ ", TO_CHAR(A_KHATU_DT, 'MM/DD HH24:MI') AS A_KHATU_DT" // 警報発生日時
        + ", TO_CHAR(A_KHATU_DT, 'MM/DD HH24:MI:SS') AS A_KHATU_DT" // 警報発生日時
        + ", A_KEIHODT_SBT"
        // CWK2-0279 PT2 修正終了
        + " FROM E_KEIHO" // エンティティ名 発生中警報 En
        + " WHERE A_BILL_ID = ?" // ビルＩＤ
        + " AND A_SOTI_ID = ?"   // 監視装置ＩＤ
        + " AND (A_TIKITANSISBT_CD = " + TikiTansiSbtCdConstants.ENGINE_TROUBLE // 地気端子種別ＣＤ = 5:エンジン故障
        + " OR A_TIKITANSISBT_CD = " + TikiTansiSbtCdConstants.ENGINE_OPERATION // 地気端子種別ＣＤ = 4:エンジン運転
        + ") ORDER BY A_TIKITANSISBT_CD DESC"; // 地気端子種別ＣＤ

    // CWK2-0279 PT2 削除開始
    ///**
    // * デバッグログの出力を行うための MessageHandlingHelper です。
    // */
    //private static final MessageHandlingHelper MHH
    //    = MessageHandlerUtil.getMessageHandlingHelper(UdgenAlarmGetDAO.class);
    // CWK2-0279 PT2 削除終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0279 PT2 対応により削除。</p>
     */
    //public UdgenAlarmGetDAO() {
    //}

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0279 PT2 対応により追加。</p>
     * @param userId ユーザID
     */
    public UdgenAlarmGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0279 PT2 対応により追加。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0279 PT2 対応により追加。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        InfoSrchBillIdBO paramBO = (InfoSrchBillIdBO) bo;
        int index = 0;

        ps.setString(++index, paramBO.getBillId());
        ps.setString(++index, paramBO.getSotiId());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0279 PT2 対応により追加。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList lst = new ArrayList();
        while (rs.next()) {

            EngEquipInfoBO record = new EngEquipInfoBO();

            // 地気端子種別ＣＤ
            record.setGroundTermKindCd(rs.getInt("A_TIKITANSISBT_CD"));
            // 警報発生日時
            record.setAlarmGenDate(rs.getString("A_KHATU_DT"));
            // 警報日時識別
            record.setKeihodtSbt(rs.getInt("A_KEIHODT_SBT"));

            lst.add(record);
        }
        return lst;
    }

    /**
     * <p>[概 要] 検索処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0279 PT2 対応により削除。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException SQL異常
     */
    //public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {
    //
    //    // 引継ぎ検索条件
    //    InfoSrchBillIdBO beInfoReqBO = (InfoSrchBillIdBO) bo;
    //    String billId = beInfoReqBO.getBillId();
    //    String sotiId = beInfoReqBO.getSotiId();
    //
    //    PreparedStatement pstmt = null;
    //    ResultSet rs = null;
    //
    //    // 結果格納(返信)用Collection
    //    List list = new ArrayList();
    //
    //    try {
    //        if (MHH.isDebug()) {
    //            MHH.debug("KEY: " + billId);
    //        }
    //
    //        // SQLのプリコンパイル
    //        pstmt = conn.prepareStatement(SELECT_SQL);
    //
    //        // SQLのパラメータ設定
    //        pstmt.setString(1, billId);
    //        pstmt.setString(2, sotiId);
    //
    //        // 処理実行
    //        rs = pstmt.executeQuery();
    //
    //        if (MHH.isDebug()) {
    //            MHH.debug("executeQuery success:");
    //        }
    //
    //        while (rs.next()) {
    //            EngEquipInfoBO ebUdAlarm = new EngEquipInfoBO();
    //            ebUdAlarm.setGroundTermKindCd((rs.getBigDecimal(1)).intValue());
    //            ebUdAlarm.setAlarmGenDate(rs.getString(2));
    //            // 結果格納用CollectionにＤＢ検索結果オブジェクトを格納
    //            list.add(ebUdAlarm);
    //            if (MHH.isDebug()) {
    //                MHH.debug("set Data: " + ebUdAlarm.toString());
    //            }
    //        }
    //        if (MHH.isDebug()) {
    //            MHH.debug("Last rowCnt: " + list.size());
    //        }
    //
    //    } finally {
    //        if (rs != null) {
    //            try {
    //                rs.close();
    //            } catch (SQLException e) {
    //                writeWarningLog(beInfoReqBO.getUserId(), e);
    //            }
    //        }
    //        if (pstmt != null) {
    //            try {
    //                pstmt.close();
    //            } catch (SQLException e) {
    //                writeWarningLog(beInfoReqBO.getUserId(), e);
    //            }
    //        }
    //    }
    //    if (MHH.isDebug()) {
    //        MHH.debug("UdgenAlarmGetDAO.select success:");
    //    }
    //    return list;
    //}


    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0279 PT2 対応により削除。</p>
     * @param userId ユーザーＩＤ
     * @param e 警告ログの出力原因となった例外
     */
    //private void writeWarningLog(String userId, Exception e) {
    //    WarningLogHelper logHelper = new WarningLogHelper();
    //    logHelper.setExecutorName(FUNCTION_NAME);
    //    logHelper.setUserId(userId);
    //    logHelper.setMessageId(RELEASE_ERROR);
    //    logHelper.setException(e);
    //    logHelper.writeLog();
    //}
}

/*
 * $Log: UdgenAlarmGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
