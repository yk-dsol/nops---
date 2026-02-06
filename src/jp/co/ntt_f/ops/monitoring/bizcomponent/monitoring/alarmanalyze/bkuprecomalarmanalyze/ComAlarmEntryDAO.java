package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.bkuprecomalarmanalyze;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 共有警報の登録クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
final class ComAlarmEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComAlarmEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "共有警報登録クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "ComAlarmEntryDAO");

    /**
     * 登録用のSQL文です。
     */
    private static final String INSERT_SQL =
        "INSERT "
        + HINT
        + " INTO E_KEIHO_KANREN ("         //発生中関連警報テーブル
        +     " A_KEIHO_ID,"               //警報ＩＤ
        +     " A_BILL_ID,"                //ビルＩＤ
        +     " A_SOTI_ID,"                //監視装置ＩＤ
        +     " A_KEIHOUSBT_CD,"           //警報種別ＣＤ
        +     " A_KEIHO_SIBT_CD,"          //警報識別ＣＤ
        +     " A_KEIHO_SIST_CD,"          //警報識別詳細ＣＤ
        +     " A_TIKITANSISBT_CD,"        //地気端子種別ＣＤ
        +     " A_MB_FLG,"                 //Ｍ系・簡易ＲＥ識別フラグ
        +     " A_TIDENMSK_FLG,"           //停電マスクフラグ
        +     " A_KEIHO_MSK_FLG,"          //警報マスクフラグ
        +     " A_REC_TIMESTAMP,"          //レコード更新日時
        +     " A_REC_UPDATE_ID"           //レコード更新者
        + " ) VALUES ( "
        +     " ?,"                        //警報ＩＤ
        +     " ?,"                        //ビルＩＤ
        +     " ?,"                        //監視装置ＩＤ
        +     " ?,"                        //警報種別ＣＤ
        +     " ?,"                        //警報識別ＣＤ
        +     " ?,"                        //警報識別詳細ＣＤ
        +     " ?,"                        //地気端子種別ＣＤ
        +     " ?,"                        //Ｍ系・簡易ＲＥ識別フラグ
        +     " ?,"                        //停電マスクフラグ
        +     " ?,"                        //警報マスクフラグ
        +     " SYSDATE,"                  //レコード更新日時
        +     " ? )";                      //レコード更新者


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザＩＤ（null）
     */
    public ComAlarmEntryDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return INSERT_SQL;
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

        ComAlarmEntryBO param = (ComAlarmEntryBO)bo;
        int index = 1;

        ps.setLong(index++, param.getKeihoId());           //警報ＩＤ
        ps.setString(index++, param.getBillId());          //ビルＩＤ
        ps.setString(index++, param.getSotiId());          //監視装置ＩＤ
        ps.setInt(index++, param.getKeihousbtCd());        //警報種別ＣＤ
        ps.setInt(index++, param.getKeihoSibtCd());        //警報識別ＣＤ
        ps.setInt(index++, param.getKeihoSistCd());        //警報識別詳細ＣＤ
        ps.setInt(index++, param.getTikitansisbtCd());     //地気端子種別ＣＤ
        ps.setInt(index++, MbFlgConstants.BKUPRE);         //Ｍ系・簡易ＲＥ識別フラグ(1)
        ps.setInt(index++, param.getTidenmskFlg());        //停電マスクフラグ
        ps.setInt(index++, param.getKeihoMskFlg());        //警報マスクフラグ
        ps.setString(index++, param.getRecUpdateId());     //レコード更新者

        return ps;
    }

}

/*
 * $Log: ComAlarmEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
