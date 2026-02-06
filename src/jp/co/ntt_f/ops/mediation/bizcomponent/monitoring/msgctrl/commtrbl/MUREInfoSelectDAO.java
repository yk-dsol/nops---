package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＭＵＲＥ情報検索クラスです。</p>
 * <p>[詳 細] 検索キーは センタ接続装置ＩＤ：centerDivId です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/06/19 CWK2-0187 PT2 対応。
 *            2008/01/09 v3_2-35 変更</p>
 * <p>Copyright(c) 2005, 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 * @author 2006/06/19 鈴木 加奈 CWK2-0187 PT2 故障対応
 * @author 2008/01/09 李 哲換 v3_2-35 変更
 */
final class MUREInfoSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MUREInfoSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＵＲＥ情報取得処理";

    /**
     * ヒント句です。
     */
    //v3_2-35 修正行
    //private static final String HINT = DBUtil.createSelHint("", "MUREInfoSelectDAO");
    private static final String HINT = DBUtil.
          createSelHint(
              "LEADING(E_CENTER_DIV) "
            + "INDEX(E_CENTER_DIV E_CENTER_DIV_N1) "
            + "INDEX(E_STFOOR E_STFOOR_P) "
            + "INDEX(E_SISNKAI E_SISNKAI_N1) "
            + "INDEX(E_SISNJGSH E_SISNJGSH_N1) "
            + "INDEX(E_CENT_TUSIN E_CENT_TUSIN_U1) "
            + "USE_NL(E_STFOOR E_SISNKAI E_SISNJGSH E_CENT_TUSIN)", "MUREInfoSelectDAO");
    //v3_2-35 追加開始
    /**
     * ヒント句１です。
     */
    private static final String HINT1 = DBUtil.
          createSelHint(
              "LEADING(E_KIKIBILL) "
            + "INDEX(E_KIKIBILL E_KIKIBILL_N8) "
            + "INDEX(E_SITEN E_SITEN_N1) "
            + "INDEX(E_EIGYO E_EIGYO_N1) "
            + "INDEX(E_SC E_SC_N1) "
            + "INDEX(E_SISNKAI E_SISNKAI_N1) "
            + "USE_NL(E_SITEN E_EIGYO E_SC E_SISNKAI)", "");
    //v3_2-35 追加終了
    /**
     * ＭＵＲＥ情報を検索するＳＱＬ文です。
     */
    private static final String SELECT_SQL =
        "SELECT" + HINT
        +   " E_CENTER_DIV.A_CENTER_DIV_ID,"                //センタ接続装置テーブル取得項目
        +   " E_CENTER_DIV.A_CENTER_DIV_ID AS A_SOTI_ID,"
        +   " E_CENTER_DIV.A_CENTER_DIV_RID AS A_KSOUCHI_RID,"
        //v3_2-35 削除行
        //+   " E_CENTER_DIV.A_TAIOUBUNRUI_CD,"
        +   " E_CENTER_DIV.A_BILL_ID,"
        +   " E_CENTER_DIV.A_FLOOR_CD,"
        +   " E_CENTER_DIV.A_SISNKAI_CD,"
        +   " E_CENTER_DIV.A_SISNJGHB_CD,"
        +   " E_CENTER_DIV.A_SISNJGBU_CD,"
        +   " E_CENTER_DIV.A_SISNJGSH_CD,"
        +   " BILL_INFO.A_BILL_RID,"                        // ビル情報テーブル取得項目
        +   " BILL_INFO.A_BLRANK_CD,"                       // （ビル+
        +   " BILL_INFO.A_SISNKAI_RID AS A_SISNKAI_BK_RID," //   ブロック支店、
        +   " BILL_INFO.A_SITEN_CD,"                        //   県域支店、
        +   " BILL_INFO.A_SITEN_RID,"                       //   サービスセンタ、
        //v3_2-35 追加行
        +   " BILL_INFO.A_SISNKAI_CD AS BILL_SISNKAI_CD,"    // 資産管理会社ＣＤ（ビル）
        +   " BILL_INFO.A_EIGYO_CD,"                        //   資産管理会社）
        +   " BILL_INFO.A_EIGYO_RID,"
        +   " BILL_INFO.A_SC_CD,"
        +   " BILL_INFO.A_SC_RID,"
        +   " E_STFOOR.A_FLOOR_NM,"                         // 設置フロアテーブル取得項目
        //v3_2-35 削除行
        //+   " E_TAIO_BUNRUI.A_TAIOUBUNRUI_NM,"              // 対応分類テーブル取得項目
        +   " E_SISNKAI.A_SISNKAI_RID AS A_SISNKAI_SO_RID," // 資産管理会社テーブル取得項目
        // CWK2-0187 PT2 修正開始
//        +   " E_SISNJGSH.A_SISNJGSH_RID "                   // 資産管理事業所テーブル取得項目
        +   " E_SISNJGSH.A_SISNJGSH_RID, "                   // 資産管理事業所テーブル取得項目
        +   " E_CENT_TUSIN.A_IP_ADDRESS, "                   // センタ接続装置・通信サーバ管理テーブル取得項目
        +   " E_CENT_TUSIN.A_PRIM_IP_ADDRESS, "
        +   " E_CENT_TUSIN.A_SCND_IP_ADDRESS, "
        +   " E_CENT_TUSIN.A_PRIM_TUSIN_FLG, "
        +   " E_CENT_TUSIN.A_SCND_TUSIN_FLG "
        // CWK2-0187 PT2 修正終了
        + " FROM"
        +   " E_CENTER_DIV"
        +     " INNER JOIN"                                 // ビル情報テーブル結合
        +     " ("                                          // （ビル情報テーブル：
        //v3_2-35 修正行
        //+       " SELECT "                                  //   ビル
        +       " SELECT " + HINT1                            //   ビル
        +         " E_KIKIBILL.A_BILL_ID,"                  //   +ブロック支店
        +         " E_KIKIBILL.A_BILL_RID,"                 //   +県域支店
        +         " E_KIKIBILL.A_SITEN_CD,"                 //   +サービスセンタ
        //v3_2-35 追加行
        +         " E_KIKIBILL.A_SISNKAI_CD,"               // 資産管理会社ＣＤ（ビル）
        +         " E_KIKIBILL.A_EIGYO_CD,"                 //   +資産管理会社）
        +         " E_KIKIBILL.A_SC_CD,"
        +         " E_KIKIBILL.A_BLRANK_CD,"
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
        +     " BILL_INFO.A_BILL_ID = E_CENTER_DIV.A_BILL_ID"
        +     " )"
        +       " INNER JOIN E_SISNKAI ON"                                 //資産管理会社テーブル結合
        +       " ("
        +         " E_CENTER_DIV.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD"
        +       " AND"
        +         " E_SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +       " )"
        +       " INNER JOIN E_SISNJGSH ON"                                //資産管理事業所テーブル結合
        +       " ("
        +         " E_CENTER_DIV.A_SISNJGSH_CD = E_SISNJGSH.A_SISNJGSH_CD"
        +       " AND"
        +         " E_SISNJGSH.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        +       " )"
        +       " INNER JOIN E_STFOOR ON"                                  //設置フロアテーブル結合
        +       " ("
        +         " E_CENTER_DIV.A_FLOOR_CD = E_STFOOR.A_FLOOR_CD"
        +       " )"
        //v3_2-35 削除開始
        //+       " LEFT JOIN E_TAIO_BUNRUI ON"                              //対応分類テーブル結合
        //+       " ("
        //+         " E_CENTER_DIV.A_TAIOUBUNRUI_CD = E_TAIO_BUNRUI.A_TAIOUBUNRUI_CD"
        //+       " )"
        //v3_2-35 削除終了
        // CWK2-0187 PT2 追加開始
        +       " INNER JOIN E_CENT_TUSIN ON"                              //センタ接続装置・通信サーバ管理結合
        +       " ("
        +         " E_CENTER_DIV.A_CENTER_DIV_ID = E_CENT_TUSIN.A_CENTER_DIV_ID"
        +       " )"
        // CWK2-0187 PT2 追加終了
        + " WHERE"
        +   " E_CENTER_DIV.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + " AND"
        +   " E_CENTER_DIV.A_CENTER_DIV_ID = ?";                            //検索キー：センタ接続装置ＩＤ

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MUREInfoSelectDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MUREInfoSelectDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public MUREInfoSelectDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] ＭＵＲＥ情報を取得するＳＱＬ文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo ＭＵＲＥ情報検索ビジネスオブジェクト
     * @return SELECT_SQL ＭＵＲＥ情報検索ＳＱＬ文
     */
    protected String createSql(IBusinessObject newBo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] ＳＱＬ文にパラメタを設定します。</p>
     * <p>[詳 細] ＭＵＲＥ情報取得のキーはセンタ接続装置ＩＤ（centerDivId）です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメタを設定するプリペアドステートメント
     * @param newBo パラメタ設定用ビジネスオブジェクト（MUREInfoSelectBO）
     * @return パラメタ設定済みのプリペアドステートメント
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected PreparedStatement setParameter(PreparedStatement newPs, IBusinessObject newBo) throws SQLException {

        final int paramCenterDivId = 1;

        MUREInfoSelectBO mureInfoSelectBO = (MUREInfoSelectBO) newBo;

        newPs.setString(paramCenterDivId, mureInfoSelectBO.getCenterDivId());

        return newPs;
    }

    /**
     * <p>[概 要] ＳＱＬ実行結果を取得します。</p>
     * <p>[詳 細] ＭＵＲＥ情報を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRs ＳＱＬ実行結果
     * @return 検索結果
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected List getResult(ResultSet newRs) throws SQLException {

        List list = new ArrayList();
        ResultSetWrap wrap = new ResultSetWrap(newRs);

        while (wrap.next()) {
            MUREInfoSelectBO mureInfo = new MUREInfoSelectBO();

            mureInfo.setCenterDivId(wrap.getString("A_CENTER_DIV_ID"));
            mureInfo.setBillId(wrap.getString("A_BILL_ID"));
            mureInfo.setFloorCd(wrap.getShort("A_FLOOR_CD"));
            //v3_2-35 削除行
            //mureInfo.setTaioubunruiCd(wrap.getShortNull("A_TAIOUBUNRUI_CD"));
            mureInfo.setSisnkaiSoCd(wrap.getShort("A_SISNKAI_CD"));
            mureInfo.setSisnjghbCd(wrap.getShort("A_SISNJGHB_CD"));
            mureInfo.setSisnjgbuCd(wrap.getShort("A_SISNJGBU_CD"));
            mureInfo.setSisnjgshCd(wrap.getInt("A_SISNJGSH_CD"));
            mureInfo.setBillRid(wrap.getLongNull("A_BILL_RID"));
            mureInfo.setBlrankCd(wrap.getByteNull("A_BLRANK_CD"));
            mureInfo.setSisnkaiBkRid(wrap.getLongNull("A_SISNKAI_BK_RID"));
            mureInfo.setSotiId(wrap.getString("A_SOTI_ID"));
            mureInfo.setKsouchiRid(wrap.getLong("A_KSOUCHI_RID"));
            mureInfo.setSitenCd(wrap.getShortNull("A_SITEN_CD"));
            mureInfo.setEigyoCd(wrap.getShortNull("A_EIGYO_CD"));
            mureInfo.setScCd(wrap.getShortNull("A_SC_CD"));
            mureInfo.setFloorNm(wrap.getString("A_FLOOR_NM"));
            //v3_2-35 削除行
            //mureInfo.setTaioubunruiNm(wrap.getString("A_TAIOUBUNRUI_NM"));
            mureInfo.setSitenRid(wrap.getLongNull("A_SITEN_RID"));
            mureInfo.setEigyoRid(wrap.getLongNull("A_EIGYO_RID"));
            mureInfo.setScRid(wrap.getLongNull("A_SC_RID"));
            mureInfo.setSisnkaiSoRid(wrap.getLong("A_SISNKAI_SO_RID"));
            mureInfo.setSisnjgshRid(wrap.getLong("A_SISNJGSH_RID"));
            // CWK2-0187 PT2 追加開始
            mureInfo.setIpAdress(wrap.getString("A_IP_ADDRESS"));
            mureInfo.setPrimIpAdress(wrap.getString("A_PRIM_IP_ADDRESS"));
            mureInfo.setScndIpAdress(wrap.getString("A_SCND_IP_ADDRESS"));
            mureInfo.setPrimTusinFlg(wrap.getIntNull("A_PRIM_TUSIN_FLG"));
            mureInfo.setScndTusinFlg(wrap.getIntNull("A_SCND_TUSIN_FLG"));
            // CWK2-0187 PT2 追加終了
            //v3_2-35 追加行
            mureInfo.setSisnkaiBillCd(wrap.getShortNull("BILL_SISNKAI_CD"));        // 資産管理会社ＣＤ（ビル）
            list.add(mureInfo);

        }

        return list;
    }

}

/*
 * $Log: MUREInfoSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */