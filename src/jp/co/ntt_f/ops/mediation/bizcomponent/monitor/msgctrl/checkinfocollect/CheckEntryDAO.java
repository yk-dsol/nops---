package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 診断登録永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/29 CWK2-0306 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 * @author 2006/5/29 野崎 啓史 CWK2-0306 SI4 バグ修正
 */
class CheckEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "CheckEntryDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CheckEntryDAO.class);

    /**
     * 実行機能名（処理名）
     */
    private static final String FUNCTION_NAME = "診断登録処理";

    /**
     * SQL(INSERT句)です。
     */
    private static final String SQL_INSERT = "INSERT "
                    + HINT
                    + " INTO E_SINDAN"
                    + " ("
                    + "A_SINDAN_ID"                 //診断ＩＤ
                    + ", A_SITEN_CD"                //ブロック支店ＣＤ
                    + ", A_SITEN_RID"               //ブロック支店履歴ＩＤ
                    + ", A_EIGYO_CD"                //県域支店ＣＤ
                    + ", A_EIGYO_RID"               //県域支店履歴ＩＤ
                    + ", A_SC_CD"                   //サービスセンタＣＤ
                    + ", A_SC_RID"                  //サービスセンタ履歴ＩＤ
                    + ", A_BILL_ID"                 //ビルＩＤ
                    + ", A_BILL_RID"                //ビル履歴ＩＤ
                    + ", A_FLOOR_CD"                //設置フロアＣＤ
                    + ", A_FLOOR_NM"                //設置フロア名称
                    + ", A_SOTI_ID"                 //監視装置ＩＤ
                    + ", A_KSOUCHI_RID"             //監視装置履歴ＩＤ
                    + ", A_SISNKAI_BK_RID"          //資産管理会社履歴ＩＤ（ビル）
                    + ", A_SISNKAI_SO_RID"          //資産管理会社履歴ＩＤ（装置）
                    + ", A_SISNJGSH_RID"            //資産管理事業所履歴ＩＤ
                    + ", A_SINDAN_SYU_MDT"          //診断情報取得日時
                    + ", A_ENSKN_ID"                //遠隔試験管理ＩＤ
                    + ", A_RE_UA_NO"                //ＲＥ・ＵＡ番号
                    + ", A_SERIAL_CH_NO"            //シリアルチャネル番号
                    + ", A_YOBI"                    //予備
                    + ", A_TIME"                    //時計情報
                    + ", A_SHORI_NO"                //処理番号
                    + ", A_TEXT_NO"                 //テキスト管理番号
                    + ", A_KIZOKU_FLG"              //継続フラグ
                    + ", A_SIKIBETU_FLG"            //識別フラグ
                    + ", A_SINDAN1"                 //診断情報１
                    + ", A_SINDAN2"                 //診断情報２
                    + ", A_SHINDAN_G"               //診断グループ識別
                    + ", A_SOUCHI_NO"               //装置番号
                    + ", A_KEKKA"                   //結果
                    + ", A_ERROR_CD"                //エラーＣＤ
                    + ", A_KO_SOTI_ID"              //子監視装置ＩＤ
                    + ", A_KO_SOTI_RID"             //子監視装置履歴ＩＤ
                    + ", A_REC_TIMESTAMP"           //レコード更新日時
                    + ", A_REC_UPDATE_ID"           //レコード更新者
                    + ") ";

    /**
     * SQL(VALUES句異常更新用)です。
     */
    private static final String SQL_VALUES_NGUPD = "VALUES "
                    + " ("
                    + "?"           //診断ＩＤ
                    + ", ?"         //ブロック支店ＣＤ
                    + ", ?"         //ブロック支店履歴ＩＤ
                    + ", ?"         //県域支店ＣＤ
                    + ", ?"         //県域支店履歴ＩＤ
                    + ", ?"         //サービスセンタＣＤ
                    + ", ?"         //サービスセンタ履歴ＩＤ
                    + ", ?"         //ビルＩＤ
                    + ", ?"         //ビル履歴ＩＤ
                    + ", ?"         //設置フロアＣＤ
                    + ", ?"         //設置フロア名称
                    + ", ?"         //監視装置ＩＤ
                    + ", ?"         //監視装置履歴ＩＤ
                    + ", ?"         //資産管理会社履歴ＩＤ（ビル）
                    + ", ?"         //資産管理会社履歴ＩＤ（装置）
                    + ", ?"         //資産管理事業所履歴ＩＤ
                    + ", SYSDATE"         //診断情報取得日時
                    + ", null"         //遠隔試験管理ＩＤ
                    + ", ?"         //ＲＥ・ＵＡ番号
                    + ", ?"         //シリアルチャネル番号
                    + ", null"         //予備
                    + ", SYSDATE"         //時計情報
                    + ", ?"         //処理番号
                    + ", ?"         //テキスト管理番号
                    + ", ?"         //継続フラグ
                    + ", ?"         //識別フラグ
                    + ", null"         //診断情報１
                    + ", null"         //診断情報２
                    + ", ?"         //診断グループ識別
                    + ", ?"         //装置番号
                    + ", ?"         //結果
                    + ", ?"         //エラーＣＤ
                    // CWK2-0306SI4 修正開始
                    // + ", null"         //子監視装置ＩＤ
                    // + ", null"         //子監視装置履歴ＩＤ
                    + ", ?"         //子監視装置ＩＤ
                    + ", ?"         //子監視装置履歴ＩＤ
                    // CWK2-0306SI4 修正終了
                    + ", SYSDATE"         //レコード更新日時
                    + ", ?"         //レコード更新者
                    + ")";

    /**
     * SQL(VALUES句正常更新用)です。
     */
    private static final String SQL_VALUES_OKUPD = "VALUES "
                    + " ("
                    + "?"           //診断ＩＤ
                    + ", ?"         //ブロック支店ＣＤ
                    + ", ?"         //ブロック支店履歴ＩＤ
                    + ", ?"         //県域支店ＣＤ
                    + ", ?"         //県域支店履歴ＩＤ
                    + ", ?"         //サービスセンタＣＤ
                    + ", ?"         //サービスセンタ履歴ＩＤ
                    + ", ?"         //ビルＩＤ
                    + ", ?"         //ビル履歴ＩＤ
                    + ", ?"         //設置フロアＣＤ
                    + ", ?"         //設置フロア名称
                    + ", ?"         //監視装置ＩＤ
                    + ", ?"         //監視装置履歴ＩＤ
                    + ", ?"         //資産管理会社履歴ＩＤ（ビル）
                    + ", ?"         //資産管理会社履歴ＩＤ（装置）
                    + ", ?"         //資産管理事業所履歴ＩＤ
                    + ", ?"         //診断情報取得日時
                    + ", ?"         //遠隔試験管理ＩＤ
                    + ", ?"         //ＲＥ・ＵＡ番号
                    + ", ?"         //シリアルチャネル番号
                    + ", null"         //予備
                    + ", ?"         //時計情報
                    + ", ?"         //処理番号
                    + ", ?"         //テキスト管理番号
                    + ", ?"         //継続フラグ
                    + ", ?"         //識別フラグ
                    + ", ?"         //診断情報１
                    + ", null"         //診断情報２
                    + ", ?"         //診断グループ識別
                    + ", ?"         //装置番号
                    + ", ?"         //結果
                    + ", ?"         //エラーＣＤ
                    + ", ?"         //子監視装置ＩＤ
                    + ", ?"         //子監視装置履歴ＩＤ
                    + ", SYSDATE"         //レコード更新日時
                    + ", ?"         //レコード更新者
                    + ")";

    /**
     * SQL(VALUES句NG電文用)です。
     */
    private static final String NG_VALUE = "VALUES "
                    + " ("
                    + "?"           //診断ＩＤ
                    + ", ?"         //ブロック支店ＣＤ
                    + ", ?"         //ブロック支店履歴ＩＤ
                    + ", ?"         //県域支店ＣＤ
                    + ", ?"         //県域支店履歴ＩＤ
                    + ", ?"         //サービスセンタＣＤ
                    + ", ?"         //サービスセンタ履歴ＩＤ
                    + ", ?"         //ビルＩＤ
                    + ", ?"         //ビル履歴ＩＤ
                    + ", ?"         //設置フロアＣＤ
                    + ", ?"         //設置フロア名称
                    + ", ?"         //監視装置ＩＤ
                    + ", ?"         //監視装置履歴ＩＤ
                    + ", ?"         //資産管理会社履歴ＩＤ（ビル）
                    + ", ?"         //資産管理会社履歴ＩＤ（装置）
                    + ", ?"         //資産管理事業所履歴ＩＤ
                    + ", ?"         //診断情報取得日時
                    + ", ?"         //遠隔試験管理ＩＤ
                    + ", ?"         //ＲＥ・ＵＡ番号
                    + ", ?"         //シリアルチャネル番号
                    + ", null"         //予備
                    + ", ?"         //時計情報
                    + ", ?"         //処理番号
                    + ", ?"         //テキスト管理番号
                    + ", ?"         //継続フラグ
                    + ", ?"         //識別フラグ
                    + ", null"         //診断情報１
                    + ", null"         //診断情報２
                    + ", ?"         //診断グループ識別
                    + ", ?"         //装置番号
                    + ", ?"         //結果
                    + ", ?"         //エラーＣＤ
                    // CWK2-0306SI4 修正開始
                    // + ", null"         //子監視装置ＩＤ
                    // + ", null"         //子監視装置履歴ＩＤ
                    + ", ?"         //子監視装置ＩＤ
                    + ", ?"         //子監視装置履歴ＩＤ
                    // CWK2-0306SI4 修正終了
                    + ", SYSDATE"         //レコード更新日時
                    + ", ?"         //レコード更新者
                    + ")";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CheckEntryDAO(String userId) {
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

        CheckEntryBO paramBO = (CheckEntryBO) bo;
        String execSql;
        switch(paramBO.getShoriKbn()) {
            case CheckEntryBO.SQL_NGUPD:
                // 異常更新用
                execSql = SQL_INSERT + SQL_VALUES_NGUPD;
                break;
            case CheckEntryBO.SQL_OKUPD:
                // 正常更新用
                execSql = SQL_INSERT + SQL_VALUES_OKUPD;
                break;
            case CheckEntryBO.SQL_MURENGUPD:
                // MURE異常更新用
                execSql = SQL_INSERT
                    + "VALUES "
                    + " ("
                    + "?"           //診断ＩＤ
                    + ", ?"         //ブロック支店ＣＤ
                    + ", ?"         //ブロック支店履歴ＩＤ
                    + ", ?"         //県域支店ＣＤ
                    + ", ?"         //県域支店履歴ＩＤ
                    + ", ?"         //サービスセンタＣＤ
                    + ", ?"         //サービスセンタ履歴ＩＤ
                    + ", ?"         //ビルＩＤ
                    + ", ?"         //ビル履歴ＩＤ
                    + ", ?"         //設置フロアＣＤ
                    + ", ?"         //設置フロア名称
                    + ", ?"         //監視装置ＩＤ
                    + ", ?"         //監視装置履歴ＩＤ
                    + ", ?"         //資産管理会社履歴ＩＤ（ビル）
                    + ", ?"         //資産管理会社履歴ＩＤ（装置）
                    + ", ?"         //資産管理事業所履歴ＩＤ
                    + ", SYSDATE"         //診断情報取得日時
                    + ", ?"         //遠隔試験管理ＩＤ
                    + ", ?"         //ＲＥ・ＵＡ番号
                    + ", ?"         //シリアルチャネル番号
                    + ", null"         //予備
                    + (paramBO.getTime() != null ? ", ?"  : ", SYSDATE")    //時計情報
                    + ", ' '"         //処理番号
                    + ", ?"         //テキスト管理番号
                    + ", ?"         //継続フラグ
                    + ", ?"         //識別フラグ
                    + ", null"         //診断情報１
                    + ", null"         //診断情報２
                    + ", ?"         //診断グループ識別
                    + ", ?"         //装置番号
                    + ", ?"         //結果
                    + ", ?"         //エラーＣＤ
                    // CWK2-0306SI4 修正開始
                    // + ", null"         //子監視装置ＩＤ
                    // + ", null"         //子監視装置履歴ＩＤ
                    + ", ?"         //子監視装置ＩＤ
                    + ", ?"         //子監視装置履歴ＩＤ
                    // CWK2-0306SI4 修正終了
                    + ", SYSDATE"         //レコード更新日時
                    + ", ?"         //レコード更新者
                    + ")";
                break;
            case CheckEntryBO.SQL_NG:
                // NG電文用
                execSql = SQL_INSERT + NG_VALUE;
                break;
            default :
                execSql = "";
                break;
        }

        return execSql;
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

        CheckEntryBO paramBO = (CheckEntryBO) bo;
        PreparedStatementWrap wrap = new PreparedStatementWrap(ps);
        int index = 0;

        switch(paramBO.getShoriKbn()) {
        case CheckEntryBO.SQL_NGUPD:
            // 異常更新用
            ps.setLong(++index, paramBO.getSindanId());          // 診断ＩＤ  #number
            ps.setInt(++index, paramBO.getSitenCd());            // ブロック支店ＣＤ  #number
            ps.setLong(++index, paramBO.getSitenRid());          // ブロック支店履歴ＩＤ  #number
            ps.setInt(++index, paramBO.getEigyoCd());            // 県域支店ＣＤ  #number
            ps.setLong(++index, paramBO.getEigyoRid());          // 県域支店履歴ＩＤ  #number
            ps.setInt(++index, paramBO.getScCd());               // サービスセンタＣＤ  #number
            ps.setLong(++index, paramBO.getScRid());              // サービスセンタ履歴ＩＤ  #number
            ps.setString(++index, paramBO.getBillId());                 // ビルＩＤ  #char
            ps.setLong(++index, paramBO.getBillRid());            // ビル履歴ＩＤ  #number
            ps.setInt(++index, paramBO.getFloorCd());            // 設置フロアＣＤ  #number
            ps.setString(++index, paramBO.getFloorNm());                // 設置フロア名称  #varchar2
            ps.setString(++index, paramBO.getSotiId());                 // 監視装置ＩＤ  #char
            ps.setLong(++index, paramBO.getKsouchiRid());         // 監視装置履歴ＩＤ  #number
            ps.setLong(++index, paramBO.getSisnkaiBkRid());      // 資産管理会社履歴ＩＤ（ビル）  #number
            ps.setLong(++index, paramBO.getSisnkaiSoRid());      // 資産管理会社履歴ＩＤ（装置）  #number
            ps.setLong(++index, paramBO.getSisnjgshRid());       // 資産管理事業所履歴ＩＤ  #number
            ps.setInt(++index, paramBO.getReUaNo());             // ＲＥ・ＵＡ番号  #number
            ps.setInt(++index, paramBO.getSerialChNo());         // シリアルチャネル番号  #number
            ps.setString(++index, paramBO.getShoriNo());                // 処理番号  #char
            ps.setInt(++index, paramBO.getTextNo());             // テキスト管理番号  #number
            ps.setInt(++index, paramBO.getKizokuFlg());           // 継続フラグ  #number
            ps.setInt(++index, paramBO.getSikibetuFlg());        // 識別フラグ  #number
            ps.setString(++index, paramBO.getShindanG());               // 診断グループ識別  #char
            ps.setString(++index, paramBO.getSouchiNo());               // 装置番号  #char
            ps.setString(++index, paramBO.getKekka());                  // 結果  #char
            ps.setString(++index, paramBO.getErrorCd());                // エラーＣＤ  #char
            // CWK2-0306SI4 追加開始
            ps.setString(++index, paramBO.getKoSotiId());               // 子監視装置ＩＤ  #char
            wrap.setLongNull(++index, paramBO.getKoSotiRid());         // 子監視装置履歴ＩＤ  #number
            // CWK2-0306SI4 追加終了
            ps.setString(++index, paramBO.getRecUpdateId());            // レコード更新者  #varchar2
            break;
        case CheckEntryBO.SQL_OKUPD:
            // 正常更新用
            ps.setLong(++index, paramBO.getSindanId());          // 診断ＩＤ  #number
            ps.setInt(++index, paramBO.getSitenCd());            // ブロック支店ＣＤ  #number
            ps.setLong(++index, paramBO.getSitenRid());          // ブロック支店履歴ＩＤ  #number
            ps.setInt(++index, paramBO.getEigyoCd());            // 県域支店ＣＤ  #number
            ps.setLong(++index, paramBO.getEigyoRid());          // 県域支店履歴ＩＤ  #number
            ps.setInt(++index, paramBO.getScCd());               // サービスセンタＣＤ  #number
            ps.setLong(++index, paramBO.getScRid());              // サービスセンタ履歴ＩＤ  #number
            ps.setString(++index, paramBO.getBillId());                 // ビルＩＤ  #char
            ps.setLong(++index, paramBO.getBillRid());            // ビル履歴ＩＤ  #number
            ps.setInt(++index, paramBO.getFloorCd());            // 設置フロアＣＤ  #number
            ps.setString(++index, paramBO.getFloorNm());                // 設置フロア名称  #varchar2
            ps.setString(++index, paramBO.getSotiId());                 // 監視装置ＩＤ  #char
            ps.setLong(++index, paramBO.getKsouchiRid());         // 監視装置履歴ＩＤ  #number
            ps.setLong(++index, paramBO.getSisnkaiBkRid());      // 資産管理会社履歴ＩＤ（ビル）  #number
            ps.setLong(++index, paramBO.getSisnkaiSoRid());      // 資産管理会社履歴ＩＤ（装置）  #number
            ps.setLong(++index, paramBO.getSisnjgshRid());       // 資産管理事業所履歴ＩＤ  #number
            ps.setTimestamp(++index, paramBO.getSindanSyuMdt());         // 診断情報取得日時  #timestamp
            wrap.setLongNull(++index, paramBO.getEnsknId());           // 遠隔試験管理ＩＤ  #number
            ps.setInt(++index, paramBO.getReUaNo());             // ＲＥ・ＵＡ番号  #number
            ps.setInt(++index, paramBO.getSerialChNo());         // シリアルチャネル番号  #number
            ps.setTimestamp(++index, paramBO.getTime());               // 時計情報  #timestamp
            ps.setString(++index, paramBO.getShoriNo());                // 処理番号  #char
            ps.setInt(++index, paramBO.getTextNo());             // テキスト管理番号  #number
            ps.setInt(++index, paramBO.getKizokuFlg());           // 継続フラグ  #number
            ps.setInt(++index, paramBO.getSikibetuFlg());        // 識別フラグ  #number
            ps.setString(++index, paramBO.getSindan1());                // 診断情報１  #varchar2
            ps.setString(++index, paramBO.getShindanG());               // 診断グループ識別  #char
            ps.setString(++index, paramBO.getSouchiNo());               // 装置番号  #char
            ps.setString(++index, paramBO.getKekka());                  // 結果  #char
            ps.setString(++index, paramBO.getErrorCd());                // エラーＣＤ  #char
            ps.setString(++index, paramBO.getKoSotiId());               // 子監視装置ＩＤ  #char
            wrap.setLongNull(++index, paramBO.getKoSotiRid());         // 子監視装置履歴ＩＤ  #number
            ps.setString(++index, paramBO.getRecUpdateId());            // レコード更新者  #varchar2
            break;
        case CheckEntryBO.SQL_MURENGUPD:
            // MURE異常更新用
            ps.setLong(++index, paramBO.getSindanId());          // 診断ＩＤ  #number
            ps.setInt(++index, paramBO.getSitenCd());            // ブロック支店ＣＤ  #number
            ps.setLong(++index, paramBO.getSitenRid());          // ブロック支店履歴ＩＤ  #number
            ps.setInt(++index, paramBO.getEigyoCd());            // 県域支店ＣＤ  #number
            ps.setLong(++index, paramBO.getEigyoRid());          // 県域支店履歴ＩＤ  #number
            ps.setInt(++index, paramBO.getScCd());               // サービスセンタＣＤ  #number
            ps.setLong(++index, paramBO.getScRid());              // サービスセンタ履歴ＩＤ  #number
            ps.setString(++index, paramBO.getBillId());                 // ビルＩＤ  #char
            ps.setLong(++index, paramBO.getBillRid());            // ビル履歴ＩＤ  #number
            ps.setInt(++index, paramBO.getFloorCd());            // 設置フロアＣＤ  #number
            ps.setString(++index, paramBO.getFloorNm());                // 設置フロア名称  #varchar2
            ps.setString(++index, paramBO.getSotiId());                 // 監視装置ＩＤ  #char
            ps.setLong(++index, paramBO.getKsouchiRid());         // 監視装置履歴ＩＤ  #number
            ps.setLong(++index, paramBO.getSisnkaiBkRid());      // 資産管理会社履歴ＩＤ（ビル）  #number
            ps.setLong(++index, paramBO.getSisnkaiSoRid());      // 資産管理会社履歴ＩＤ（装置）  #number
            ps.setLong(++index, paramBO.getSisnjgshRid());       // 資産管理事業所履歴ＩＤ  #number
            wrap.setLongNull(++index, paramBO.getEnsknId());           // 遠隔試験管理ＩＤ  #number
            ps.setInt(++index, paramBO.getReUaNo());             // ＲＥ・ＵＡ番号  #number
            ps.setInt(++index, paramBO.getSerialChNo());         // シリアルチャネル番号  #number
            if (paramBO.getTime() != null) {
                ps.setTimestamp(++index, paramBO.getTime());         // 時計情報
            }
            ps.setInt(++index, paramBO.getTextNo());             // テキスト管理番号  #number
            ps.setInt(++index, paramBO.getKizokuFlg());           // 継続フラグ  #number
            ps.setInt(++index, paramBO.getSikibetuFlg());        // 識別フラグ  #number
            ps.setString(++index, paramBO.getShindanG());               // 診断グループ識別  #char
            ps.setString(++index, paramBO.getSouchiNo());               // 装置番号  #char
            ps.setString(++index, paramBO.getKekka());                  // 結果  #char
            ps.setString(++index, paramBO.getErrorCd());                // エラーＣＤ  #char
            // CWK2-0306SI4 追加開始
            ps.setString(++index, paramBO.getKoSotiId());               // 子監視装置ＩＤ  #char
            wrap.setLongNull(++index, paramBO.getKoSotiRid());         // 子監視装置履歴ＩＤ  #number
            // CWK2-0306SI4 追加終了
            ps.setString(++index, paramBO.getRecUpdateId());            // レコード更新者  #varchar2
            break;
        case CheckEntryBO.SQL_NG:
            // NG更新用
            ps.setLong(++index, paramBO.getSindanId());          // 診断ＩＤ  #number
            ps.setInt(++index, paramBO.getSitenCd());            // ブロック支店ＣＤ  #number
            ps.setLong(++index, paramBO.getSitenRid());          // ブロック支店履歴ＩＤ  #number
            ps.setInt(++index, paramBO.getEigyoCd());            // 県域支店ＣＤ  #number
            ps.setLong(++index, paramBO.getEigyoRid());          // 県域支店履歴ＩＤ  #number
            ps.setInt(++index, paramBO.getScCd());               // サービスセンタＣＤ  #number
            ps.setLong(++index, paramBO.getScRid());              // サービスセンタ履歴ＩＤ  #number
            ps.setString(++index, paramBO.getBillId());                 // ビルＩＤ  #char
            ps.setLong(++index, paramBO.getBillRid());            // ビル履歴ＩＤ  #number
            ps.setInt(++index, paramBO.getFloorCd());            // 設置フロアＣＤ  #number
            ps.setString(++index, paramBO.getFloorNm());                // 設置フロア名称  #varchar2
            ps.setString(++index, paramBO.getSotiId());                 // 監視装置ＩＤ  #char
            ps.setLong(++index, paramBO.getKsouchiRid());         // 監視装置履歴ＩＤ  #number
            ps.setLong(++index, paramBO.getSisnkaiBkRid());      // 資産管理会社履歴ＩＤ（ビル）  #number
            ps.setLong(++index, paramBO.getSisnkaiSoRid());      // 資産管理会社履歴ＩＤ（装置）  #number
            ps.setLong(++index, paramBO.getSisnjgshRid());       // 資産管理事業所履歴ＩＤ  #number
            ps.setTimestamp(++index, paramBO.getSindanSyuMdt());         // 診断情報取得日時  #timestamp
            wrap.setLongNull(++index, paramBO.getEnsknId());           // 遠隔試験管理ＩＤ  #number
            ps.setInt(++index, paramBO.getReUaNo());             // ＲＥ・ＵＡ番号  #number
            ps.setInt(++index, paramBO.getSerialChNo());         // シリアルチャネル番号  #number
            ps.setTimestamp(++index, paramBO.getTime());         // 時計情報
            ps.setString(++index, paramBO.getShoriNo());         // 処理番号
            ps.setInt(++index, paramBO.getTextNo());             // テキスト管理番号  #number
            ps.setInt(++index, paramBO.getKizokuFlg());           // 継続フラグ  #number
            ps.setInt(++index, paramBO.getSikibetuFlg());        // 識別フラグ  #number
            ps.setString(++index, paramBO.getShindanG());               // 診断グループ識別  #char
            ps.setString(++index, paramBO.getSouchiNo());               // 装置番号  #char
            ps.setString(++index, paramBO.getKekka());                  // 結果  #char
            ps.setString(++index, paramBO.getErrorCd());                // エラーＣＤ  #char
            // CWK2-0306SI4 追加開始
            ps.setString(++index, paramBO.getKoSotiId());               // 子監視装置ＩＤ  #char
            wrap.setLongNull(++index, paramBO.getKoSotiRid());         // 子監視装置履歴ＩＤ  #number
            // CWK2-0306SI4 追加終了
            ps.setString(++index, paramBO.getRecUpdateId());            // レコード更新者  #varchar2
            break;
        default :
            break;
        }
        return ps;
    }
}

/*
 * $Log: CheckEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */