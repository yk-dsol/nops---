package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備状態要求管理単一テーブル登録永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
class EquipStatReqManageEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatReqManageEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EquipStatReqManageEntryDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "設備状態要求管理単一テーブル登録";

    /**
     * SQLです。
     */
    private static final String SQL = "INSERT "
                    + HINT
                    + " INTO E_REQUEST"
                    + " ("
                    + " A_YOUKYUK_ID"
                    + ", A_YOKYUP_ID"
                    + ", A_YOUKYU_SBT"
                    + ", A_JYOTAISBT_FLG"
                    + ", A_USER_ID"
                    + ", A_TERM_ID"
                    + ", A_IP_ADDRESS"
                    + ", A_GAMEN_ID"
                    + ", A_SESSION_ID"
                    + ", A_HWEB_FLG"
                    + ", A_BILL_ID"
                    + ", A_XFER_ID"
                    + ", A_SOTI_ID"
                    + ", A_ENKSE_ID"
                    + ", A_AUTO_REM_ID"
                    + ", A_UNTNG_ID"
                    + ", A_ONDG_ID"
                    + ", A_TEIKAN_KID"
                    + ", A_ENSKN_ID"
                    + ", A_YOUKYU_ID"
                    + ", A_REC_TIMESTAMP"
                    + ", A_REC_UPDATE_ID"
                    + ") VALUES ("
                    + " ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, SYSDATE, ?"
                    + ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EquipStatReqManageEntryDAO(String userId) {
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        EquipStatReqManageEntryBO paramBO = (EquipStatReqManageEntryBO) bo;
        PreparedStatementWrap psw = new PreparedStatementWrap(ps);

        int index = 0;
        psw.setLong(++index, paramBO.getYoukyukId()); // 要求管理ID
        psw.setLongNull(++index, paramBO.getYokyupId()); // 親要求管理ID
        psw.setInt(++index, paramBO.getYoukyuSbt()); // 要求種別CD
        psw.setIntNull(++index, paramBO.getJyotaisbtFlg()); // 状態種別フラグ
        psw.setString(++index, paramBO.getUserId()); // ユーザID
        psw.setString(++index, paramBO.getTermId()); // 端末管理ID
        psw.setString(++index, paramBO.getIpAddress()); // IPアドレス
        psw.setString(++index, paramBO.getGamenId()); // 画面ID
        psw.setString(++index, paramBO.getSessionId()); // セッションID
        psw.setInt(++index, paramBO.getHwebFlg()); // 保守WEB識別フラグ
        psw.setString(++index, paramBO.getBillId()); // ビルID
        psw.setString(++index, paramBO.getXferId()); // 情報転送装置ID
        psw.setString(++index, paramBO.getSotiId()); // 監視装置ID
        psw.setLongNull(++index, paramBO.getEnkseId()); // 遠隔制御設定ID
        psw.setString(++index, paramBO.getAutoRemId()); // 自動遠隔試験スケジュールID
        psw.setLongNull(++index, paramBO.getUntngId()); // 運転状態グループID
        psw.setLongNull(++index, paramBO.getOndgId()); // 温度情報グループID
        psw.setLongNull(++index, paramBO.getTeikanKid()); // 定間隔計測管理ID
        psw.setLongNull(++index, paramBO.getEnsknId()); // 遠隔試験管理ID
        psw.setLongNull(++index, paramBO.getYoukyuId()); // 要求ID
        psw.setString(++index, paramBO.getRecUpdateId()); // レコード更新者
        return ps;
    }
}

/*
 * $Log: EquipStatReqManageEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */