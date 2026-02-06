package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 設定不可登録対象遠隔制御設定の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public class SetupBadEntryTargetRemoteCtrlSetupGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupBadEntryTargetRemoteCtrlSetupGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "設定不可登録対象遠隔制御設定の取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "SetupBadEntryTargetRemoteCtrlSetupGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SetupBadEntryTargetRemoteCtrlSetupGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + " B.A_SOTI_ID"
                    + ", D.A_ENKSE_ID"
                    + ", D.A_SEIGYOKOMOKU"
                    + ", D.A_SITU_ONDO_MAE"
                    + ", D.A_ONDO_MAE_S"
                    + ", D.A_ONDO_MAE_H"
                    + " FROM"
                    + " E_XFER A"
                    + ", E_SOTI B"
                    + ", E_REMCONTL C"
                    + ", E_MACS_REMCONTL_S D"
                    + " WHERE"
                    + " A.A_CENTER_DIV_ID = ?"
                    + " AND"
                    + " A.A_XFERUA_NO = ?"
                    + " AND"
                    + " A.A_GENYOU_FLG = ?"
                    + " AND"
                    + " B.A_XFER_ID = A.A_XFER_ID"
                    + " AND"
                    + " B.A_SERIAL_CH_NO = ?"
                    + " AND"
                    + " B.A_GENYOU_FLG = ?"
                    + " AND"
                    + " C.A_SOTI_ID = B.A_SOTI_ID"
                    + " AND"
                    + " C.A_CONTL_KBN = ?"
                    + " AND"
                    + " C.A_JIKKOU_DT <= SYSDATE"
                    + " AND"
                    + " D.A_ENKSE_ID = C.A_ENKSE_ID"
                    + " ORDER BY A_JIKKOU_DT DESC";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public SetupBadEntryTargetRemoteCtrlSetupGetDAO(String userId) {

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

        SetupBadEntryTargetRemoteCtrlSetupGetBO paramBO = (SetupBadEntryTargetRemoteCtrlSetupGetBO) bo;
        int index = 0;

        ps.setString(++index, paramBO.getCenterDivId());        // センタ接続装置ID
        ps.setInt(++index, paramBO.getXferuaNo());              // 情報転送装置UA
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);         // 現用フラグ：現用
        ps.setInt(++index, paramBO.getSerialChNo());            // シリアルチャネル番号
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);         // 現用フラグ：現用
        ps.setInt(++index, ContlKbnCdConstants.TEMPT_CHANGE);   // 制御区分ＣＤ：温度変更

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
            SetupBadEntryTargetRemoteCtrlSetupGetBO record =
                    new SetupBadEntryTargetRemoteCtrlSetupGetBO();

            record.setSotiId(rs.getString("A_SOTI_ID"));
            record.setEnkseId(rs.getLong("A_ENKSE_ID"));
            record.setSeigyokomoku(rs.getString("A_SEIGYOKOMOKU"));
            record.setSituOndoMae(rs.getString("A_SITU_ONDO_MAE"));
            record.setOndoMaeS(rs.getString("A_ONDO_MAE_S"));
            record.setOndoMaeH(rs.getString("A_ONDO_MAE_H"));

            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: SetupBadEntryTargetRemoteCtrlSetupGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
