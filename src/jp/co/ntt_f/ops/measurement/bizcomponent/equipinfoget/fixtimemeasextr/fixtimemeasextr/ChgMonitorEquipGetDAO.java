package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
// CWK2-0036PT3 追加行
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;

/**
 * <p>[概 要] 監視装置情報取得クラスです。</p>
 * <p>[詳 細] 定時計測採取変更処理で対象となる監視装置情報を取得するSQLを発行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/23 CWK2-0305 PT 対応。
 *            2006/09/29 CWK2-0036 PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/03/23 藤本 薫 CWK2-0305 PT バグ修正
 * @author 2006/09/29 野崎 啓史 CWK2-0036 PT3 故障対応
 */
final class ChgMonitorEquipGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ChgMonitorEquipGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ChgMonitorEquipGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "監視装置情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "ChgMonitorEquipGetDAO");

    /**
     * SQLです。
     */
    private static final String SQL =
        "SELECT "
        + HINT
        + " DISTINCT"
        +   " T.A_SCHE_EXE"                          // スケジュール実行間隔
        +   ", TR.A_TEIJI_YOUKYU_ID"                 // 定時計測要求ＩＤ
        +   ", S.A_XFER_ID"                          // 情報転送装置ID
        +   ", X.A_CENTER_DIV_ID"                    // センタ接続装置ID
        +   ", X.A_XFERUA_NO"                        // 情報転送装置UA
        + " FROM"
        +   " E_TEIIJ_TIME_LINE T"                   // 定時計測スケジュール
        +   ", E_TEIIJ_TIME_LINE_S TS"               // 定時計測スケジュール詳細
        +   ", E_TEIIJ_REQ TR"                       // 定時計測要求管理
        +   ", E_SOTI S"                             // 監視装置
        +   ", E_XFER X"                             // 情報転送装置
        + " WHERE"
        +   " T.A_TEIJI_SCHE_ID = ?"
        +   " AND"
        // CWK2-0305PT 修正開始
        // +   " TR.A_TEIJI_SCHE_ID = ?"
        // +   " AND"
        // +   " TS.A_TEIJI_SCHE_ID = ?"
        // +   " AND"
        // +   " TS.A_YOKYU_POS_FLG = ?"
        +   " TS.A_TEIJI_SCHE_ID = T.A_TEIJI_SCHE_ID"
        +   " AND"
        +   " TS.A_YOKYU_POS_FLG = ?"
        +   " AND"
        +   " TR.A_TEIJI_SCHE_ID = T.A_TEIJI_SCHE_ID"
        +   " AND"
        +   " TR.A_CENTER_DIV_ID = X.A_CENTER_DIV_ID"
        // CWK2-0305PT 修正終了
        +   " AND"
        +   " S.A_SOTI_ID = TS.A_SOTI_ID"
        +   " AND"
        +   " S.A_SOTI_IF_CD <> ?"
        +   " AND"
        +   " S.A_GENYOU_FLG = ?"
        +   " AND"
        +   " X.A_XFER_ID = S.A_XFER_ID"
        +   " AND"
        +   " X.A_GENYOU_FLG = ?"
        // CWK2-0036PT3 追加開始
        +   " AND"
        +   " TR.A_JYOTAISBT_FLG = " + JyotaiSbtFlgConstants.FIN
        // CWK2-0036PT3 追加終了
        +   " ORDER BY X.A_CENTER_DIV_ID, S.A_XFER_ID"; // センタ接続ID、情報転送装置ID

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public ChgMonitorEquipGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }


    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 電文送信処理で、センタ接続装置、情報転送装置ごとに処理を行うため、
     *            センタ接続装置、情報転送装置の順でソートします。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                                                            throws SQLException {

        // 監視装置情報
        ChgMonitorEquipGetBO condBO = (ChgMonitorEquipGetBO)bo;

        int index = 1;
        ps.setLong(index++, condBO.getTeijiScheId());
        // CWK2-0305PT 削除開始
        // ps.setLong(index++, condBO.getTeijiScheId());
        // ps.setLong(index++, condBO.getTeijiScheId());
        // CWK2-0305PT 削除終了
        ps.setInt(index++, condBO.getYokyuPosFlg());
        ps.setInt(index++, condBO.getSotiIfCd());
        ps.setInt(index++, condBO.getGenyouFlg());
        ps.setInt(index++, condBO.getGenyouFlg());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();

        while (rs.next()) {
            ChgMonitorEquipGetBO record = new ChgMonitorEquipGetBO();
            record.setScheExe(rs.getInt("A_SCHE_EXE"));
            record.setTeijiYoukyuId(rs.getInt("A_TEIJI_YOUKYU_ID"));
            record.setXferId(rs.getString("A_XFER_ID"));
            record.setCenterDivId(rs.getString("A_CENTER_DIV_ID"));
            record.setXferuaNo(rs.getInt("A_XFERUA_NO"));

            list.add(record);
        }

        return list;
    }

}

/*
 * $Log: ChgMonitorEquipGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
