package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.autoremotetest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 監視装置取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public class AutoRemoteTestMonitorEquipInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestMonitorEquipInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "監視装置取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "AutoRemoteTestMonitorEquipInfoGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AutoRemoteTestMonitorEquipInfoGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT
        + " D.A_SERIAL_CH_NO"                   // シリアルチャネル番号
        + ", A.A_XFERUA_NO"                     // 情報転送装置UA
        + ", C.A_SKNJIS_CD"                     // 試験状態CD
        + " FROM"
        + " E_XFER A"                           // 情報転送装置
        + ", E_REQUEST B"                       // 要求管理
        + ", E_AUTO_REMSIKEN C"                 // 自動遠隔試験スケジュール
        + ", E_SOTI D"                          // 監視装置
        + " WHERE"
        + " A.A_CENTER_DIV_ID = ?"              // センタ接続装置ID
        + " AND"
        + " A.A_GENYOU_FLG = ?"                 // 現用フラグ
        + " AND"
        + " B.A_XFER_ID = A.A_XFER_ID"          // 情報転送装置ID
        + " AND"
        + " B.A_YOUKYU_SBT = ?"                 // 要求種別CD
        + " AND"
        + " C.A_AUTO_REM_ID = B.A_AUTO_REM_ID"  // 自動遠隔試験スケジュールID
        + " AND"
        + " C.A_ERROR_CD = ?"                   // エラーCD
        + " AND"
        + " C.A_KIDO_MDT >= SYSDATE - 1/24"     // 起動日時
        + " AND"
        + " D.A_SOTI_ID = C.A_SOTI_ID"          // 監視装置ID
        + " AND"
        + " D.A_GENYOU_FLG = ?";                // 現用フラグ

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public AutoRemoteTestMonitorEquipInfoGetDAO(String userId) {

        super(FUNCTION_NAME, userId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        return SQL;
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        AutoRemoteTestMonitorEquipInfoGetBO paramBO = (AutoRemoteTestMonitorEquipInfoGetBO) bo;

        ps.setString(1, paramBO.getCenterDivId());              // センタ接続装置ID
        ps.setInt(2, GenyouFlgConstants.FLAG_ON);               // 現用データ
        ps.setInt(3, YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST); // 自動遠隔試験
        ps.setString(4, ErrorCdConstants.MURE_COMM_ERROR);      // MURE通信異常
        ps.setInt(5, GenyouFlgConstants.FLAG_ON);               // 現用データ

        return ps;
    }


    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList lst = new ArrayList();
        while (rs.next()) {
            AutoRemoteTestMonitorEquipInfoGetBO record = new AutoRemoteTestMonitorEquipInfoGetBO();

            record.setSerialChNo(rs.getInt("A_SERIAL_CH_NO"));          // シリアルチャネル番号
            record.setXferuaNo(rs.getInt("A_XFERUA_NO"));               // 情報転送装置ID
            record.setSknjisCd(rs.getInt("A_SKNJIS_CD"));               // 試験状態CD

            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: AutoRemoteTestMonitorEquipInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
