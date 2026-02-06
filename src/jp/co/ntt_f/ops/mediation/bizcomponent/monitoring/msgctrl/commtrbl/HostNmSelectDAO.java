package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ホスト名検索クラスです。</p>
 * <p>[詳 細] 検索キーは センタ接続装置ＩＤ です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class HostNmSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HostNmSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ホスト名取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "HostNmSelectDAO");

    /**
     * ユニット情報検索ＳＱＬ文です。
     */
    private static final String SELECT_SQL =
        "SELECT" + HINT
        +   " E_XFERUNIT.A_HOST_NM"                                             //
        + " FROM"                                                                //
        +   " E_XFERUNIT"                                                        //
        + " WHERE"                                                               //
        +   " E_XFERUNIT.A_CENTER_DIV_ID = ?"                                    // 検索キー①：
        + " AND "                                                                //  センタ接続装置ＩＤ
        +   " E_XFERUNIT.A_XFERUNIT_SBT = ?"                                     // 検索キー②：
        + " AND"                                                                 //  情報転送装置ユニット種別
        +   " E_XFERUNIT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON           //
        + " ORDER BY"                                                            //
        +   " E_XFERUNIT.A_XFERUNIT_ID";                                         //

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public HostNmSelectDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public HostNmSelectDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] ＵＮＩＴ情報を取得するＳＱＬ文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo ＲＥ情報検索ビジネスオブジェクト
     * @return SELECT_SQL ＲＥ情報検索ＳＱＬ文
     */
    protected String createSql(IBusinessObject newBo) {
       return SELECT_SQL;
    }

    /**
     * <p>[概 要] ＳＱＬ文にパラメタを設定します。</p>
     * <p>[詳 細] ユニット情報取得のキーは センタ接続装置ＩＤ、情報転送装置ユニット種別 です。
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメタを設定するプリペアドステートメント
     * @param newBo パラメタ設定用ビジネスオブジェクト（REInfoSelectBO）
     * @return パラメタ設定済みのプリペアドステートメント
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected PreparedStatement setParameter(PreparedStatement newPs, IBusinessObject newBo) throws SQLException {

        final int paramCenterDivId = 1;
        final int paramXferUnitSbt = 2;

        UNITInfoSelectBO hostNmSelect = (UNITInfoSelectBO) newBo;
        newPs.setString(paramCenterDivId, hostNmSelect.getCenterDivId());
        newPs.setInt(paramXferUnitSbt, hostNmSelect.getXferUnitSbt());

        return newPs;
    }

    /**
     * <p>[概 要] ＳＱＬ実行結果を取得します。</p>
     * <p>[詳 細] ユニット情報を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRs ＳＱＬ実行結果
     * @return 検索結果
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected List getResult(ResultSet newRs) throws SQLException {

        List list = new ArrayList();
        ResultSetWrap wrap = new ResultSetWrap(newRs);

        while (wrap.next()) {
            UNITInfoSelectBO hostNmSelect = new UNITInfoSelectBO();

            hostNmSelect.setHostNm(wrap.getString("A_HOST_NM"));

            list.add(hostNmSelect);
        }

        return list;
    }

}

/*
 * $Log: HostNmSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */