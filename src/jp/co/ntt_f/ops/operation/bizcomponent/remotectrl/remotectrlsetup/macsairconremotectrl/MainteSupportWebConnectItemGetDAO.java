package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.AbstractMACSAirconRemoteCtrlRequestMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 保守支援Ｗｅｂ接続項目の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/7 CWK2-0102 SI3 対応。
              2006/4/27 CWK2-0011 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/3/7 藤本 薫 CWK2-0102 SI3 SQL改善
 * @author 2006/4/27 梅崎 聡 CWK2-0011 SP 故障対応
 */
public final class MainteSupportWebConnectItemGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MainteSupportWebConnectItemGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "保守支援Ｗｅｂ接続項目の取得";

    // CWK2-0102 SI3 修正開始
    // /**
    //  * ヒント句です。
    //  */
    // private static final String HINT = DBUtil.createSelHint("", "MainteSupportWebConnectItemGetDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint
        ("LEADING(a) USE_NL(a b) INDEX(a E_REQUEST_N6) INDEX(b E_REQUEST_N8)", "MainteSupportWebConnectItemGetDAO");
    // CWK2-0102 SI3 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MainteSupportWebConnectItemGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL
            = "SELECT"
            + HINT
            + " a.A_YOUKYUK_ID AS COLUMN1"
            + ",b.A_YOUKYUK_ID  AS COLUMN2"
            + ",a.A_SOTI_ID AS COLUMN3"
            + ",a.A_ENKSE_ID AS COLUMN4"
            + ",b.A_UNTNG_ID AS COLUMN5"
            + ",a.A_ONDG_ID AS COLUMN6"
            + " FROM"
            + " E_REQUEST a"
            + ",E_REQUEST b"
            + " WHERE"
            + " a.A_YOUKYUK_ID = b.A_YOKYUP_ID(+)";


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MainteSupportWebConnectItemGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        // SQL
        StringBuffer sql = new StringBuffer(SQL);

        // 起動元区分
        if (((MainteSupportWebConnectItemGetBO) bo).getStartKbn()
                == AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_REMOTECTRLEND) {
            // （遠隔制御終了要求電文）の場合
            sql.append(" AND a.A_YOUKYUK_ID = ?");
            sql.append(" AND a.A_YOUKYU_SBT = ?");
            // CWK2-0011 SP 修正開始
//          sql.append(" AND b.A_YOUKYU_SBT = ?");
            sql.append(" AND b.A_YOUKYU_SBT(+) = ?");
            // CWK2-0011 SP 修正終了
        } else if (((MainteSupportWebConnectItemGetBO) bo).getStartKbn()
                == AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_MAINTE_TEMPTSETUP_END) {
            // 保守支援ｗｅｂMACS空調設備用温度設定値変更の場合
            sql.append(" AND a.A_ONDG_ID = ?");
        } else {
            // 上記以外の場合
            sql.append(" AND a.A_SOTI_ID = ?");
            sql.append(" AND a.A_YOUKYU_SBT = ?");
            // CWK2-0011 SP 修正開始
//          sql.append(" AND b.A_YOUKYU_SBT = ?");
            sql.append(" AND b.A_YOUKYU_SBT(+) = ?");
            // CWK2-0011 SP 修正終了
        }

        return sql.toString();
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

        MainteSupportWebConnectItemGetBO paramBO = (MainteSupportWebConnectItemGetBO) bo;

        // パラメータインデックス
        int index = 0;
        // 起動元区分
        if (((MainteSupportWebConnectItemGetBO) bo).getStartKbn()
                == AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_REMOTECTRLEND) {
            // （遠隔制御終了要求電文）の場合
            // 要求管理ID（取得条件）
            ps.setLong(++index, paramBO.getCondYoukyukId());
            // 要求種別CD（遠隔制御）
            ps.setInt(++index, YoukyuSbtConstants.REMOTE_CONTROL);
            // 要求種別CD（運転状態情報収集）
            ps.setInt(++index, YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        } else if (((MainteSupportWebConnectItemGetBO) bo).getStartKbn()
                == AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_MAINTE_TEMPTSETUP_END) {
            // 保守支援ｗｅｂMACS空調設備用温度設定値変更の場合
            // 温度情報グループID
            ps.setLong(++index, paramBO.getOndgId());
        } else {
            // 上記以外の場合
            // 監視装置ID（取得条件）
            ps.setString(++index, paramBO.getCondSotiId());
            // 要求種別CD（遠隔制御）
            ps.setInt(++index, YoukyuSbtConstants.REMOTE_CONTROL);
            // 要求種別CD（運転状態情報収集）
            ps.setInt(++index, YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        }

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
    protected List getResult(ResultSet rs)
            throws SQLException {

        List list = new ArrayList();

        // 検索結果
        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);
            while (rsWrap.next()) {
                MainteSupportWebConnectItemGetBO resultBO = new MainteSupportWebConnectItemGetBO();

                // 要求管理ID
                resultBO.setYoukyukId(rsWrap.getLong("COLUMN1"));
                // 要求管理ID（運転状態情報収集）
                resultBO.setOpeYoukyukId(rsWrap.getLong("COLUMN2"));
                // 監視装置ID
                resultBO.setSotiId(rsWrap.getString("COLUMN3"));
                // 遠隔制御設定ID
                resultBO.setEnkseId(rsWrap.getLongNull("COLUMN4"));
                // 運転状態グループID
                resultBO.setUntngId(rsWrap.getLongNull("COLUMN5"));
                // 温度情報グループID
                resultBO.setOndgId(rsWrap.getLongNull("COLUMN6"));

                list.add(resultBO);
            }
        }

        return list;
    }
}
/*
 * $Log: MainteSupportWebConnectItemGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
