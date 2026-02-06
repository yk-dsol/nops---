package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.combolistget;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComEigyoComboBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// CW32-0378 SI追加開始
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
// CW32-0378 SI追加終了
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
// CW32-0378 SI追加開始
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
// CW32-0378 SI追加終了

/**
 * <p>[概 要] コンボ・一覧リスト取得BCです。</p>
 * <p>[詳 細] 要求種別ごとにBC呼出し。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/01 CW32-0378SI 修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 平山 剛士 初版
 * @author 2008/04/01 平山 剛士 CW32-0378SI修正
 */

public class KanniThrhldWizComboListGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizComboListGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "コンボ・一覧リスト取得BC";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(KanniThrhldWizComboListGetBC.class);

    /**
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR = "CZ00101";

    /**
     * 排他エラーメッセージIDです。
     */
    private static final String LOCK_ERROR = "CZ00120";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public KanniThrhldWizComboListGetBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        // リクエストBO
        OpeFstActSptComComboListGetReqBO req = null;
        // レスポンスBO
        OpeFstActSptComComboListGetResBO res = null;

        try {
            // コネクションの取得をします。
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            // 電文からリクエストBOを取得
            req = (OpeFstActSptComComboListGetReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            res = new OpeFstActSptComComboListGetResBO(req);

            // 結果異常に設定
            res.setReqSbt(req.getReqSbt());
            res.setComboSbt(req.getComboSbt());
            res.setListSbt(req.getListSbt());
            res.setProcResult(OpeFstActSptComComboListGetResBO.PROCRESULT_ERR);
            res.setProcessResult(ProcessResultConstants.ERROR);

            // メソッド返却値格納領域
            List result = new ArrayList();

            // 配列数の取得
            int []reqComboSbt = req.getComboSbt();
            int []reqListSbt  = req.getListSbt();
            // 要求種別が1（コンボリスト取得）または3（コンボリスト及び一覧リスト取得）の場合
            if (req.getReqSbt() == OpeFstActSptComComboListGetReqBO.REQSBT_COMBOGET
                    || req.getReqSbt() == OpeFstActSptComComboListGetReqBO.REQSBT_COMBO_LISTGET) {
                // コンボリスト種別に設定されている要求数分、ループする
                for (int i = 0; i < reqComboSbt.length; i++) {
                    switch (req.getComboSbt()[i]) {
                    case OpeFstActSptComComboListGetReqBO.COMBOSBT_EIGYO:
                        // 県域コンボリスト取得処理
                        OpeFstActSptComComboListGetResBO eigyoRes = new OpeFstActSptComComboListGetResBO();
                        result = comboGetEigyo(conn, req, eigyoRes);

                        res.setEigyoComboList(result);
                        res.setKansiFlg(eigyoRes.getKansiFlg());
                        // CW32-0378 SI修正開始
                        // if (res.getKansiFlg() == OpeFstActSptComComboListGetResBO.KANSI_FLG_KOBETU
                        //         && result.size() == 1) {
                        if (result.size() == 1) {
                        // CW32-0378 SI修正終了

                            // 県域コンボリスト取得処理で取得した、県域支店CDを、要求BOに設定する
                            OpeFstActSptComEigyoComboBO eigyoCombo =
                                           (OpeFstActSptComEigyoComboBO)res.getEigyoComboList().get(0);
                            req.setEigyoCd(eigyoCombo.getEigyoCd());

                            // 要求BOの個別監視フラグに個別監視フラグを設定する
                            req.setKansiFlg(eigyoRes.getKansiFlg());

                            // サービスセンタコンボリスト取得処理
                            result = comboGetSc(conn, req);
                            res.setScComboList(result);
                            // コンボリスト用配列数に、配列数（1レコード）+1を設定する
                            int []resComboSbt = new int[reqComboSbt.length + 1];

                            // 一覧リスト種別取得時にリスト取得はないため配列数0を設定する
                            resComboSbt[0] = reqComboSbt[0];

                            // コンボリスト用配列数[1]に、2（サービスセンタコンボリスト）を設定する
                            resComboSbt[reqComboSbt.length] = OpeFstActSptComComboListGetReqBO.COMBOSBT_SC;
                            res.setComboSbt(resComboSbt);

                            // ビル一覧リスト取得処理
                            result = listGetKikibill(conn, req);
                            res.setBillList(result);
                            // 県域コンボ取得時にリスト取得はないため配列数１を設定する
                            int []resListSbt = new int[1];
                            resListSbt[0] = OpeFstActSptComComboListGetReqBO.LISTSBT_BILL;
                            // リスト用配列数[1]に、1（ビル一覧リスト）を設定する
                            res.setListSbt(resListSbt);
                            res.setReqSbt(OpeFstActSptComComboListGetReqBO.REQSBT_COMBO_LISTGET);

                        }
                        break;
                    case OpeFstActSptComComboListGetReqBO.COMBOSBT_SC:
                        // サービスセンタコンボリスト取得処理
                        result = comboGetSc(conn, req);
                        res.setScComboList(result);
                        break;
                    case OpeFstActSptComComboListGetReqBO.COMBOSBT_FLOOR:
                        // フロアコンボリスト取得処理
                        result = comboGetStfoor(conn, req);
                        res.setFloorComboList(result);
                        break;
                    case OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTIGN:
                        // 設備群コンボリスト取得処理
                        result = comboGetSotign(conn, req);
                        res.setSotignComboList(result);
                        break;
                    case OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTISBT:
                        // 設備種別群コンボリスト取得処理
                        result = comboGetSotisbt(conn, req);
                        res.setSothisbtComboList(result);
                        break;
                    default:
                        break;
                    }
                }
            }
            // 要求種別が2（一覧リスト取得）または3（コンボリスト及び一覧リスト取得）の場合
            if (req.getReqSbt() == OpeFstActSptComComboListGetReqBO.REQSBT_LISTGET
                    || req.getReqSbt() == OpeFstActSptComComboListGetReqBO.REQSBT_COMBO_LISTGET) {
                // 一覧リスト種別に設定されている要求数分、ループする
                for (int i = 0; i < reqListSbt.length; i++) {
                    switch (req.getListSbt()[i]) {
                    case OpeFstActSptComComboListGetReqBO.LISTSBT_BILL:
                        // ビル一覧リスト取得処理
                        result = listGetKikibill(conn, req);
                        res.setBillList(result);
                        break;
                    case OpeFstActSptComComboListGetReqBO.LISTSBT_SETUBIGOKI:
                        // 設備・号器一覧リスト取得処理
                        result = listGetSoti(conn, req);
                        res.setSetubiGokiList(result);
                        break;
                    case OpeFstActSptComComboListGetReqBO.LISTSBT_KEISOKU:
                        // 計測内容一覧リスト取得処理
                        result = listGetKeisoku(conn, req);
                        res.setKeisokuList(result);
                        break;
                    default:
                        break;
                    }
                }
            }

            //検索結果-正常
            res.setProcessResult(ProcessResultConstants.NORMAL);
            res.setProcResult(OpeFstActSptComComboListGetResBO.PROCRESULT_OK);

        } catch (SQLException sqle) {
            // 競合発生の場合
            if (sqle.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                // エラー電文
                res.setDialogMessageId(LOCK_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
            // 競合以外のSQLエラーの場合
            } else {
                // エラー電文
                res.setDialogMessageId(SQL_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR,
                        new String[] {String.valueOf(sqle.getErrorCode())}));
            }
            throw new EscapeBusinessComponentException();
        // その他エラーが発生した場合
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        }
    }

    /**
     * <p>[概 要] 県域コンボリスト取得処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @param res 結果パラメータ(output)
     * @return result 結果リスト
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List comboGetEigyo(DBConnection conn,
            OpeFstActSptComComboListGetReqBO req, OpeFstActSptComComboListGetResBO res)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        // メソッドの返却値格納領域
        List result = null;

        // （初期値）個別監視／基本監視区分に初期値２：基本監視を設定する
        res.setKansiFlg(OpeFstActSptComComboListGetResBO.KANSI_FLG_KIHON);

        // 個別監視／基本監視区分取得DAOの呼出し
        dao = new KanniThrhldWizComboGetEigyoDAO(req.getUserId());
        result = (List) dao.select(conn, req);

        // 検索結果が正常(レコードあり)の場合
        if (result.size() > 0) {
            // 検索結果が正常の場合、取得結果の先頭レコードを取得
            OpeFstActSptComComboListGetResBO daoRes = (OpeFstActSptComComboListGetResBO) result.get(0);

            // CW32-0378 SI修正開始
//            // 取得結果の値が1（個別監視）の場合、個別監視／基本監視区分に1（個別監視）を設定
//            if (daoRes.getKansiFlg() == OpeFstActSptComComboListGetResBO.KANSI_FLG_KOBETU) {
//                // 個別監視／基本監視区分の格納
//                res.setKansiFlg(daoRes.getKansiFlg());
//            }

            // ユーザー区分が11（監視端末）の場合
            if (req.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER) {
                // 「個別監視／基本監視区分取得DAO」で取得した監視端末種別CDが2（ピンポイント端末）の場合
                if (daoRes.getKansiTermSbtCd() == KTermSbtConstants.PINPOINT) {
                    // 個別監視／基本監視区分に3（ピンポイント）を設定
                    res.setKansiFlg(OpeFstActSptComComboListGetResBO.KANSI_FLG_PINPOINT);
                // 「個別監視／基本監視区分取得DAO」で取得した個別監視フラグが1（個別監視）の場合
                } else if (daoRes.getKansiFlg() == OpeFstActSptComComboListGetResBO.KANSI_FLG_KOBETU) {
                    // 個別監視／基本監視区分に1（個別監視）を設定
                    res.setKansiFlg(OpeFstActSptComComboListGetResBO.KANSI_FLG_KOBETU);
                }
            // ユーザー区分が12（統制措置者端末）の場合
            } else if (req.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
                // 「個別監視／基本監視区分取得DAO」で取得した個別監視フラグが1（個別監視）の場合
                if (daoRes.getKansiFlg() == OpeFstActSptComComboListGetResBO.KANSI_FLG_KOBETU) {
                    // 個別監視／基本監視区分に1（個別監視）を設定
                    res.setKansiFlg(OpeFstActSptComComboListGetResBO.KANSI_FLG_KOBETU);
                }
            }
            // CW32-0378 SI修正終了
        }

        // 個別監視／基本監視区分による処理の振分け
        // 県域コンボリスト個別監視エリア取得DAOの呼出し
        if (res.getKansiFlg() == OpeFstActSptComComboListGetResBO.KANSI_FLG_KOBETU) {
            dao = new KanniThrhldWizComboGetEigyoKobetuDAO(req.getUserId());
        // CW32-0378 SI修正開始
        // 県域コンボリストピンポイント取得DAOの呼出し
        } else if (res.getKansiFlg() == OpeFstActSptComComboListGetResBO.KANSI_FLG_PINPOINT) {
            dao = new KanniThrhldWizComboGetEigyoPinpointDAO(req.getUserId());
        // CW32-0378 SI修正終了
        // 県域コンボリスト基本監視エリア取得DAOの呼出し
        } else {
            dao = new KanniThrhldWizComboGetEigyoKihonDAO(req.getUserId());
        }
        result = (List) dao.select(conn, req);

        return result;
    }

    /**
     * <p>[概 要] サービスセンタコンボリスト取得処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return result 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List comboGetSc(DBConnection conn, OpeFstActSptComComboListGetReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        // メソッドの返却値格納領域
        List result = null;

        // 個別監視／基本監視区分が個別監視エリアの場合
        if (req.getKansiFlg() == OpeFstActSptComComboListGetResBO.KANSI_FLG_KOBETU) {
            // サービスセンタコンボリスト個別監視エリア取得処理DAOの呼出し
            dao = new KanniThrhldWizComboGetScKobetuDAO(req.getUserId());
        // CW32-0378 SI修正開始
        // 個別監視／基本監視区分がピンポイントの場合
        } else if (req.getKansiFlg() == OpeFstActSptComComboListGetResBO.KANSI_FLG_PINPOINT) {
            // サービスセンタコンボリストピンポイント取得DAOの呼出し
            dao = new KanniThrhldWizComboGetScPinpointDAO(req.getUserId());
        // CW32-0378 SI修正終了
        // 個別監視／基本監視区分が基本監視エリアの場合
        } else {
            // サービスセンタコンボリスト基本監視エリア取得処理DAOの呼出し
            dao = new KanniThrhldWizComboGetScKihonDAO(req.getUserId());
        }
        // 処理結果を格納
        result = (List) dao.select(conn, req);

        return result;
    }
    /**
     * <p>[概 要] フロアコンボリスト取得処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return result 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List comboGetStfoor(DBConnection conn, OpeFstActSptComComboListGetReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        // メソッドの返却値格納領域
        List result = null;

        //フロアコンボリスト取得DAOの呼出し
        dao = new KanniThrhldWizComboGetStfoorDAO(req.getUserId());
        // 結果を格納する
        result = (List) dao.select(conn, req);

        return result;
    }

    /**
     * <p>[概 要] 設備群コンボリスト取得処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return result 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List comboGetSotign(DBConnection conn, OpeFstActSptComComboListGetReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        // メソッドの返却値格納領域
        List result = null;

        //設備群コンボリスト取得DAOの呼出し
        dao = new KanniThrhldWizComboGetSotignDAO(req.getUserId());

        // 結果を格納する
        result = (List) dao.select(conn, req);

        return result;
    }

    /**
     * <p>[概 要] 設備種別群コンボリスト取得処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return result 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List comboGetSotisbt(DBConnection conn, OpeFstActSptComComboListGetReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        // メソッドの返却値格納領域
        List result = null;

        //設備種別群コンボリスト取得処理DAOの呼出し
        dao = new KanniThrhldWizComboGetSotisbtDAO(req.getUserId());

        // 結果を格納する
        result = (List) dao.select(conn, req);

        return result;
    }

    /**
     * <p>[概 要] ビル一覧リスト取得処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return result 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List listGetKikibill(DBConnection conn, OpeFstActSptComComboListGetReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        // メソッドの返却値格納領域
        List result = null;

        // 個別監視／基本監視区分が個別監視エリアの場合
        if (req.getKansiFlg() == OpeFstActSptComComboListGetResBO.KANSI_FLG_KOBETU) {
            // ビル一覧リスト個別監視エリア取得DAOの呼出し
            dao = new KanniThrhldWizListGetKikibillKobetuDAO(req.getUserId());
        // CW32-0378 SI修正開始
        // 個別監視／基本監視区分がピンポイントの場合
        } else if (req.getKansiFlg() == OpeFstActSptComComboListGetResBO.KANSI_FLG_PINPOINT) {
            // ビル一覧リストピンポイント取得DAOの呼出し
            dao = new KanniThrhldWizListGetKikibillPinpointDAO(req.getUserId());
        // CW32-0378 SI修正終了
        // 個別監視／基本監視区分が基本監視エリアの場合
        } else {
            // ビル一覧リスト基本監視エリア取得DAOの呼出し
            dao = new KanniThrhldWizListGetKikibillKihonDAO(req.getUserId());
        }
        // 結果を格納する
        result = (List) dao.select(conn, req);

        return result;
    }

    /**
     * <p>[概 要] 設備・号器一覧リスト取得処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return result 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List listGetSoti(DBConnection conn, OpeFstActSptComComboListGetReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        // メソッドの返却値格納領域
        List result = null;

        //設備・号器一覧リスト取得DAOの呼出し
        dao = new KanniThrhldWizListGetSotiDAO(req.getUserId());

        // 結果を格納する
        result = (List) dao.select(conn, req);

        return result;
    }

    /**
     * <p>[概 要] 計測内容一覧リスト取得処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return result 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List listGetKeisoku(DBConnection conn, OpeFstActSptComComboListGetReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        // メソッドの返却値格納領域
        List result = null;

        //計測内容一覧リスト取得DAOの呼出し
        dao = new KanniThrhldWizListGetKeisokuDAO(req.getUserId());
        // 結果を格納する
        result = (List) dao.select(conn, req);

        return result;
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 処理開始 #####");
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            MHH.debug(getFunctionName() + " ###### 処理終了 #####");
        }
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: KanniThrhldWizComboListGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
