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
 * <p>[概 要] ＲＥ情報検索クラスです。</p>
 * <p>[詳 細] 検索キーは <li>センタ接続装置ＩＤ：centerDivId</li>、
 *            <li>ＲＥ・ＵＡ番号(情報転送装置ＵＡ)：reuaNo</li> です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2008/01/09 v3_2-35 変更。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 * @author 2008/01/09 李 哲換 v3_2-35 変更
 */
final class REInfoSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: REInfoSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＲＥ情報取得処理";

    /**
     * ヒント句です。
     */
    //v3_2-35 修正開始
    //private static final String HINT = DBUtil.createSelHint("", "REInfoSelectDAO");
    private static final String HINT = DBUtil.createSelHint("LEADING(E_XFER) "
        + "INDEX(E_XFER E_XFER_N1) "
        + "INDEX(E_STFOOR E_STFOOR_P) "
        + "INDEX(E_SISNKAI E_SISNKAI_N1) "
        + "INDEX(E_SISNJGSH E_SISNJGSH_N1) "
        + "USE_NL(E_STFOOR E_SISNKAI E_SISNJGSH BILL_INFO) ", "REInfoSelectDAO");
    //v3_2-35 修正終了
    /**
     * ヒント句1です。
     */
    //v3_2-35 追加開始
    private static final String HINT1 = DBUtil.createSelHint(" LEADING(E_KIKIBILL) "
            + "INDEX(E_KIKIBILL E_KIKIBILL_N1) "
            + "INDEX(E_SITEN E_SITEN_N1) "
            + "INDEX(E_EIGYO E_EIGYO_N1) "
            + "INDEX(E_SC E_SC_N1) "
            + "INDEX(E_SISNKAI E_SISNKAI_N1) "
            + "USE_NL(E_SITEN E_EIGYO E_SC E_SISNKAI) ", "");
    //v3_2-35 追加終了
    /**
     * ＲＥ情報を検索するＳＱＬ文です。
     */
    private static final String SELECT_SQL =
        "SELECT" + HINT
        +   " E_XFER.A_CENTER_DIV_ID,"                                      // 情報転送装置テーブル取得項目
        +   " E_XFER.A_XFER_ID,"
        +   " E_XFER.A_XFER_ID AS A_SOTI_ID,"
        +   " E_XFER.A_XFER_RID AS A_KSOUCHI_RID,"
        +   " E_XFER.A_BILL_ID,"
        //v3_2-35 削除行
        //+   " E_XFER.A_TAIOUBUNRUI_CD,"
        +   " E_XFER.A_FLOOR_CD,"
        +   " E_XFER.A_SISNKAI_CD,"
        +   " E_XFER.A_SISNJGHB_CD,"
        +   " E_XFER.A_SISNJGBU_CD,"
        +   " E_XFER.A_SISNJGSH_CD,"
        +   " BILL_INFO.A_BILL_RID,"                                        // ビル情報テーブル取得項目
        +   " BILL_INFO.A_SITEN_CD,"
        +   " BILL_INFO.A_EIGYO_CD,"
        +   " BILL_INFO.A_SC_CD,"
        +   " BILL_INFO.A_BLRANK_CD,"
        +   " BILL_INFO.A_SISNKAI_RID AS A_SISNKAI_BK_RID,"
        +   " BILL_INFO.A_SITEN_RID,"
        +   " BILL_INFO.A_EIGYO_RID,"
        +   " BILL_INFO.A_SC_RID,"
        //v3_2-35 追加行
        +   " BILL_INFO.A_SISNKAI_CD AS BILL_SISNKAI_CD,"    // 資産管理会社ＣＤ（ビル）
        //v3_2-35 削除行
        //+   " E_TAIO_BUNRUI.A_TAIOUBUNRUI_NM,"                              // 対応分類テーブル取得項目
        +   " E_STFOOR.A_FLOOR_NM,"                                         // 設置フロアテーブル取得項目
        +   " E_SISNKAI.A_SISNKAI_RID AS A_SISNKAI_SO_RID,"                 // 資産管理会社テーブル取得項目
        +   " E_SISNJGSH.A_SISNJGSH_RID"                                    // 資産管理事業所テーブル取得項目
        + " FROM"
        +   " E_XFER"
        //v3_2-35 削除開始
        //+     " LEFT JOIN E_TAIO_BUNRUI ON"                                 // 対応分類テーブル結合
        //+     " ("
        //+       " E_XFER.A_TAIOUBUNRUI_CD = E_TAIO_BUNRUI.A_TAIOUBUNRUI_CD"
        //+     " )"
        //v3_2-35 削除終了
        +     " INNER JOIN E_STFOOR ON"                                     // 設置フロアテーブル結合
        +     " ("
        +       " E_XFER.A_FLOOR_CD = E_STFOOR.A_FLOOR_CD"
        +     " )"
        +     " INNER JOIN E_SISNKAI ON"                                    // 資産管理会社テーブル結合
        +     " ("
        +       " E_XFER.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD"
        +     " AND"
        +       " E_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +     " )"
        +     " INNER JOIN E_SISNJGSH ON"                                   // 資産管理事業所テーブル結合
        +     " ("
        +       " E_XFER.A_SISNJGSH_CD = E_SISNJGSH.A_SISNJGSH_CD"
        +     " AND"
        +       " E_SISNJGSH.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +     " )"
        +     " INNER JOIN"                                                 // ビル情報テーブル結合
        +     " ("                                                          // （ビルテーブル+
        //v3_2-35 修正行
        //+       " SELECT"                                                   //   ブロック支店、
        +       " SELECT " + HINT1                                                  //   ブロック支店、
        +         " E_KIKIBILL.A_BILL_ID,"                                  //   県域支店、
        +         " E_KIKIBILL.A_BILL_RID,"                                 //   サービスセンタテーブル）
        +         " E_KIKIBILL.A_SITEN_CD,"
        +         " E_KIKIBILL.A_EIGYO_CD,"
        +         " E_KIKIBILL.A_SC_CD,"
        +         " E_KIKIBILL.A_BLRANK_CD,"
        //v3_2-35 追加行
        +         " E_KIKIBILL.A_SISNKAI_CD,"                               // 資産管理会社ＣＤ（ビル）
        +         " E_SITEN.A_SITEN_RID,"
        +         " E_EIGYO.A_EIGYO_RID,"
        +         " E_SC.A_SC_RID,"
        +         " E_SISNKAI.A_SISNKAI_RID"
        +       " FROM"
        +         " E_KIKIBILL"
        +           " INNER JOIN E_SITEN ON"
        +           " ("
        +             " E_SITEN.A_SITEN_CD = E_KIKIBILL.A_SITEN_CD"
        +           " AND"
        +             " E_SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +           " )"
        +           " INNER JOIN E_EIGYO ON"
        +           " ("
        +             " E_EIGYO.A_EIGYO_CD = E_KIKIBILL.A_EIGYO_CD"
        +           " AND"
        +             " E_EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +           " )"
        +           " INNER JOIN E_SC ON"
        +           " ("
        +             " E_SC.A_SC_CD = E_KIKIBILL.A_SC_CD"
        +           " AND"
        +             " E_SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +           " )"
        +           " INNER JOIN E_SISNKAI ON"
        +           " ("
        +             " E_SISNKAI.A_SISNKAI_CD = E_KIKIBILL.A_SISNKAI_CD"
        +           " AND"
        +             " E_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +           " )"
        +       " WHERE"
        +         " E_KIKIBILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +     " )"
        +     " BILL_INFO ON"
        +     " ("
        +       " BILL_INFO.A_BILL_ID = E_XFER.A_BILL_ID"
        +     " )"
        + " WHERE"
        +   " E_XFER.A_CENTER_DIV_ID = ?"                                   // 検索キー①：センタ接続装置ＩＤ
        + " AND"
        +   " E_XFER.A_XFERUA_NO = ?"                                       // 検索キー②：情報転送装置ＵＡ（ＲＥ・ＵＡ番号）
        + " AND"
        +   " E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public REInfoSelectDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public REInfoSelectDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] ＲＥ情報を取得するＳＱＬ文を作成します。</p>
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
     * <p>[詳 細] ＲＥ情報取得のキーは<li>センタ接続装置ＩＤ：centerDivId</p>
     *            <li>ＲＥ・ＵＡ番号（情報転送装置ＵＡ）：reuaNo</li><br>です。
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメタを設定するプリペアドステートメント
     * @param newBo パラメタ設定用ビジネスオブジェクト（REInfoSelectBO）
     * @return パラメタ設定済みのプリペアドステートメント
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected PreparedStatement setParameter(PreparedStatement newPs, IBusinessObject newBo)
        throws SQLException {

        final int paramCenterDivId = 1;
        final int paramReuaNo = 2;

        REInfoSelectBO reInfoSelectBO = (REInfoSelectBO) newBo;

        newPs.setString(paramCenterDivId, reInfoSelectBO.getCenterDivId());
        newPs.setShort(paramReuaNo, reInfoSelectBO.getReuaNo());

        return newPs;
    }

    /**
     * <p>[概 要] ＳＱＬ実行結果を取得します。</p>
     * <p>[詳 細] ＲＥ情報を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRs ＳＱＬ実行結果
     * @return 検索結果
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected List getResult(ResultSet newRs) throws SQLException {

        List list = new ArrayList();
        ResultSetWrap wrap = new ResultSetWrap(newRs);

        while (wrap.next()) {
            REInfoSelectBO reInfo = new REInfoSelectBO();

            reInfo.setCenterDivId(wrap.getString("A_CENTER_DIV_ID"));
            reInfo.setXferId(wrap.getString("A_XFER_ID"));
            reInfo.setBillId(wrap.getString("A_BILL_ID"));
            reInfo.setFloorCd(wrap.getShort("A_FLOOR_CD"));
            //v3_2-35 削除行
            //reInfo.setTaioubunruiCd(wrap.getShortNull("A_TAIOUBUNRUI_CD"));
            reInfo.setSisnkaiSoCd(wrap.getShort("A_SISNKAI_CD"));
            reInfo.setSisnjghbCd(wrap.getShort("A_SISNJGHB_CD"));
            reInfo.setSisnjgbuCd(wrap.getShort("A_SISNJGBU_CD"));
            reInfo.setSisnjgshCd(wrap.getInt("A_SISNJGSH_CD"));
            reInfo.setBillRid(wrap.getLong("A_BILL_RID"));
            reInfo.setBlrankCd(wrap.getByteNull("A_BLRANK_CD"));
            reInfo.setSisnkaiBkRid(wrap.getLongNull("A_SISNKAI_BK_RID"));
            reInfo.setSotiId(wrap.getString("A_SOTI_ID"));
            reInfo.setKsouchiRid(wrap.getLong("A_KSOUCHI_RID"));
            reInfo.setSitenCd(wrap.getShortNull("A_SITEN_CD"));
            reInfo.setEigyoCd(wrap.getShortNull("A_EIGYO_CD"));
            reInfo.setScCd(wrap.getShortNull("A_SC_CD"));
            reInfo.setFloorNm(wrap.getString("A_FLOOR_NM"));
            //v3_2-35 削除行
            //reInfo.setTaioubunruiNm(wrap.getString("A_TAIOUBUNRUI_NM"));
            reInfo.setSitenRid(wrap.getLongNull("A_SITEN_RID"));
            reInfo.setEigyoRid(wrap.getLongNull("A_EIGYO_RID"));
            reInfo.setScRid(wrap.getLongNull("A_SC_RID"));
            reInfo.setSisnkaiSoRid(wrap.getLong("A_SISNKAI_SO_RID"));
            reInfo.setSisnjgshRid(wrap.getLong("A_SISNJGSH_RID"));
            //v3_2-35 追加行
            reInfo.setSisnkaiBillCd(wrap.getShortNull("BILL_SISNKAI_CD"));        // 資産管理会社ＣＤ（ビル）
            list.add(reInfo);
        }

        return list;
    }

}

/*
 * $Log: REInfoSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */