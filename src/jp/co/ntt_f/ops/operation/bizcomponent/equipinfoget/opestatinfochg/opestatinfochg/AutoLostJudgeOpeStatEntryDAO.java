package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 自動劣化判定運転状態登録クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/10 v2_2-51 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2007/01/10 野崎 啓史 v2_2-51 変更
 */
final class AutoLostJudgeOpeStatEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoLostJudgeOpeStatEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "自動劣化判定運転状態登録";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("",
                    "AutoLostJudgeOpeStatEntryDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AutoLostJudgeOpeStatEntryDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "INSERT "
                    + HINT
                    + " INTO E_AUTO_OPE"
                    + " ("
                    + " A_AUTO_OPE_ID"
                    + ", A_SITEN_CD"
                    + ", A_SITEN_RID"
                    + ", A_EIGYO_CD"
                    + ", A_EIGYO_RID"
                    + ", A_SC_CD"
                    + ", A_SC_RID"
                    + ", A_BILL_ID"
                    + ", A_BILL_RID"
                    + ", A_FLOOR_CD"
                    + ", A_FLOOR_NM"
                    + ", A_SOTI_ID"
                    + ", A_KSOUCHI_RID"
                    + ", A_SIKEN_LAST_MDT"
                    + ", A_BSKN_ST"
                    + ", A_SINDAN_KEISOKU_NM"
                    + ", A_YORYO"
                    + ", A_SIKEN_NEXT_MDT"
                    + ", A_REC_TIMESTAMP"
                    + ", A_REC_UPDATE_ID"
                    + ")"
                    //v2_2-51 変更開始
                    //+ " SELECT"
                    //+ " A_AUTO_OPE_ID_SEQ.NEXTVAL"
                    //+ ", SOTI.A_SITEN_CD"
                    //+ ", SITEN.A_SITEN_RID"
                    //+ ", SOTI.A_EIGYO_CD"
                    //+ ", EIGYO.A_EIGYO_RID"
                    //+ ", SOTI.A_SC_CD"
                    //+ ", SC.A_SC_RID"
                    //+ ", SOTI.A_BILL_ID"
                    //+ ", BILL.A_BILL_RID"
                    //+ ", SOTI.A_FLOOR_CD"
                    //+ ", FOOR.A_FLOOR_NM"
                    //+ ", SOTI.A_SOTI_ID"
                    //+ ", SOTI.A_KSOUCHI_RID"
                    //+ ", ?"
                    //+ ", ?"
                    //+ ", ?"
                    //+ ", ?"
                    //+ ", ?"
                    //+ ", SYSDATE"
                    //+ ", ?"
                    //+ " FROM"
                    //+ " E_SOTI SOTI, E_SITEN SITEN, E_EIGYO EIGYO, E_SC SC, E_KIKIBILL BILL, E_STFOOR FOOR"
                    //+ " WHERE"
                    //+ " SOTI.A_SOTI_ID = ?"
                    //+ " AND SOTI.A_GENYOU_FLG (+) = ?"
                    //+ " AND SITEN.A_SITEN_CD = SOTI.A_SITEN_CD"
                    //+ " AND SITEN.A_GENYOU_FLG (+) = ?"
                    //+ " AND EIGYO.A_EIGYO_CD (+) = SOTI.A_EIGYO_CD"
                    //+ " AND EIGYO.A_GENYOU_FLG (+) = ?"
                    //+ " AND SC.A_SC_CD (+) = SOTI.A_SC_CD"
                    //+ " AND SC.A_GENYOU_FLG (+) = ?"
                    //+ " AND BILL.A_BILL_ID (+) = SOTI.A_BILL_ID"
                    //+ " AND BILL.A_GENYOU_FLG (+) = ?"
                    //+ " AND FOOR.A_FLOOR_CD (+) = SOTI.A_FLOOR_CD";
                    + " VALUES"
                    + " (A_AUTO_OPE_ID_SEQ.NEXTVAL"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", ?"
                    + ", SYSDATE"
                    + ", ?)";
                    //v2_2-51 変更終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public AutoLostJudgeOpeStatEntryDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {
        AutoLostJudgeOpeStatEntryBO paramBo = (AutoLostJudgeOpeStatEntryBO) bo;
        PreparedStatementWrap wrap = new PreparedStatementWrap(ps);
        int index = 0;
        //v2_2-51 追加開始
        wrap.setShortNull(++index, paramBo.getSitenCd());
        ps.setLong(++index, paramBo.getSitenRid());
        wrap.setShortNull(++index, paramBo.getEigyoCd());
        ps.setLong(++index, paramBo.getEigyoRid());
        wrap.setShortNull(++index, paramBo.getScCd());
        ps.setLong(++index, paramBo.getScRid());
        ps.setString(++index, paramBo.getBillId());
        ps.setLong(++index, paramBo.getBillRid());
        ps.setShort(++index, paramBo.getFloorCd());
        ps.setString(++index, paramBo.getFloorNm());
        ps.setString(++index, paramBo.getSotiId());
        ps.setLong(++index, paramBo.getKsouchiRid());
        //v2_2-51 追加終了
        ps.setTimestamp(++index, paramBo.getSikenLastMdt());
        wrap.setIntNull(++index, paramBo.getBsknSt());
        ps.setString(++index, paramBo.getSindanKeisokuNm());
        ps.setString(++index, paramBo.getYoryo());
        ps.setTimestamp(++index, paramBo.getSikenNextMdt());
        ps.setString(++index, paramBo.getRecUpdateId());
        //v2_2-51 削除開始
        //// 登録条件
        //ps.setString(++index, paramBo.getSotiId());
        //ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        //ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        //ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        //ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        //ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        //v2_2-51 削除終了
        return ps;
    }
}
/*
 * $Log: AutoLostJudgeOpeStatEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
