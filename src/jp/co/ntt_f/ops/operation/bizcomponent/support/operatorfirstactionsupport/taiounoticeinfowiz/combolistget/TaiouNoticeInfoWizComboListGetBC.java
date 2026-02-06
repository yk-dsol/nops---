package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.combolistget;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComComboListGetResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeihouNaiyoListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComSotignComboBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizResBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.combolistget.KanniThrhldWizComboGetEigyoKihonDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.combolistget.KanniThrhldWizComboGetScKihonDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.combolistget.KanniThrhldWizComboGetSotignDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.combolistget.KanniThrhldWizComboGetSotisbtDAO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.combolistget.KanniThrhldWizListGetKikibillKihonDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] コンボ・一覧リスト取得BCです。</p>
 * <p>[詳 細] 要求種別ごとにBC呼出し。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 平山 剛士 初版
 */

public class TaiouNoticeInfoWizComboListGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizComboListGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "コンボ・一覧リスト取得BC";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TaiouNoticeInfoWizComboListGetBC.class);

    /**
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR = "CZ00101";

    /**
     * 排他エラーメッセージIDです。
     */
    private static final String LOCK_ERROR = "CZ00120";

    /**
     * 条件展開　結果リスト設定オフセット
     * 県域支店名称(1行目)、サービスセンタ名称(2行目)のため、オフセットは2を設定
     */
    private static final int TENKAI_OFFSET = 2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TaiouNoticeInfoWizComboListGetBC(BusinessComponentContext context) {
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
            // メソッド返却値格納領域
            List result = null;

            // 処理結果に9（異常）をデフォルト設定する
            res.setReqSbt(req.getReqSbt());
            res.setComboSbt(req.getComboSbt());
            res.setListSbt(req.getListSbt());
            res.setProcResult(TaiouNoticeInfoWizResBO.PROCRESULT_ERR);
            res.setProcessResult(ProcessResultConstants.ERROR);

            // 要求種別、コンボリスト種別、一覧種別リスト種別により処理を振り分ける
            if (req.getReqSbt() == OpeFstActSptComComboListGetReqBO.REQSBT_COMBOGET
                    || req.getReqSbt() == OpeFstActSptComComboListGetReqBO.REQSBT_COMBO_LISTGET) {
                // 要求種別が１（コンボリスト取得）または、３（コンボリストおよび一覧リスト取得）の場合
                for (int count = 0; count < req.getComboSbt().length; count++) {
                    // コンボリスト種別に設定されている要求数分順に行う。
                    switch (req.getComboSbt()[count]) {

                    case OpeFstActSptComComboListGetReqBO.COMBOSBT_EIGYO:
                        // 県域コンボリスト取得処理を行う
                        result = comboGetEigyo(conn, req);
                    res.setEigyoComboList(result);
                    break;
                    case OpeFstActSptComComboListGetReqBO.COMBOSBT_SC:
                        // サービスセンタコンボリスト取得処理を行う
                        result = comboGetSc(conn, req);
                    res.setScComboList(result);
                    break;
                    case OpeFstActSptComComboListGetReqBO.COMBOSBT_FLOOR:
                        // フロアコンボリスト取得処理を行う
                        result = comboGetStfoor(conn, req);
                    res.setFloorComboList(result);
                    break;
                    case OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTIGN_SOTISBT:
                        // 設備群+設備種別群コンボリスト取得処理を行う
                        result = comboGetSotign(conn, req);
                    res.setSotignComboList(result);
                    // 電文中の装置群CDが999（設定無し）の場合
                    if (req.getSotignCd() == 999) {
                        // 装置群CDに取得した先頭レコードの値を設定する
                        OpeFstActSptComSotignComboBO sotignComboBO = (OpeFstActSptComSotignComboBO) result.get(0);
                        req.setSotignCd(sotignComboBO.getSotignCD());
                    }
                    // 設備種別群コンボリスト取得処理を行う
                    result = comboGetSotisbt(conn, req);
                    res.setSothisbtComboList(result);
                    break;
                    case OpeFstActSptComComboListGetReqBO.COMBOSBT_SOTISBT:
                        // 設備種別群コンボリスト取得処理を行う
                        result = comboGetSotisbt(conn, req);
                    res.setSothisbtComboList(result);
                    break;
                    case OpeFstActSptComComboListGetReqBO.COMBOSBT_SISNKAI:
                        // 資産管理会社コンボリスト取得処理を行う
                        result = comboGetSisnkai(conn, req);
                    res.setSisnkaiComboList(result);
                    break;
                    case OpeFstActSptComComboListGetReqBO.COMBOSBT_TAIOUBUNRUI:
                        // 対応分類コンボリスト取得処理を行う
                        result = comboGetTaiobunrui(conn, req);
                    res.setTaioubunruiComboList(result);
                    break;
                    case OpeFstActSptComComboListGetReqBO.COMBOSBT_KEIHOUSBT:
                        // 警報種別コンボリスト取得処理を行う
                        result = comboGetkeihousbt(conn, req);
                    res.setKeihouSbtComboList(result);
                    break;
                    default:
                        break;
                    }
                }
            }

            if (req.getReqSbt() == OpeFstActSptComComboListGetReqBO.REQSBT_LISTGET
                    || req.getReqSbt() == OpeFstActSptComComboListGetReqBO.REQSBT_COMBO_LISTGET) {
                // 要求種別が２（一覧リスト取得）または、３（コンボリストおよび一覧リスト取得）の場合
                for (int count = 0; count < req.getListSbt().length; count++) {
                    // 一覧リスト種別に設定されている要求数分順に行う
                    switch (req.getListSbt()[count]) {
                    case OpeFstActSptComComboListGetReqBO.LISTSBT_BILL:
                        // ビル一覧リスト取得処理BC
                        result = listGetKikibill(conn, req);
                    res.setBillList(result);
                    break;
                    case OpeFstActSptComComboListGetReqBO.LISTSBT_SETUBIGOKI:
                        // 設備・号器一覧リスト取得処理BC
                        result = listGetSoti(conn, req);
                    res.setSetubiGokiList(result);
                    break;
                    case OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_COM:
                        // 警報内容（共通）一覧リスト取得処理BC
                        result = listGetKeihouNaiyoCom(conn, req);
                    res.setKeihouNaiyoComList(result);
                    break;
                    case OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_BILL:
                        // 警報内容（ビル）一覧リスト取得処理BC
                        result = listGetKeihouNaiyoBill(conn, req);
                    res.setKeihouNaiyoBillList(result);
                    break;
                    case OpeFstActSptComComboListGetReqBO.LISTSBT_KEIHOU_SOTI:
                        // 警報内容（装置）一覧リスト取得処理BC
                        result = listGetKeihouNaiyoSoti(conn, req);
                    res.setKeihouNaiyoSotiList(result);
                    break;
                    case OpeFstActSptComComboListGetReqBO.LISTSBT_JOKENTENKAI:
                        // 条件展開一覧リスト取得処理BC
                        result = listGetJoukenTenkai(conn, req);
                    res.setJokenTenkaiList(result);
                    break;
                    default:
                        break;
                    }
                }
            }

            //検索結果-正常
            res.setProcessResult(ProcessResultConstants.NORMAL);
            res.setProcResult(KanniThrhldWizResBO.PROCRESULT_OK);

        } catch (SQLException sqle) {
            // 競合発生の場合
            if (sqle.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                // エラー電文
                res.setDialogMessageId(LOCK_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
            } else {
                // エラー電文
                res.setDialogMessageId(SQL_ERROR);
                res.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR,
                        new String[] {String.valueOf(sqle.getErrorCode())}));
            }
            throw new EscapeBusinessComponentException();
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
     * @return result 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List comboGetEigyo(DBConnection conn, OpeFstActSptComComboListGetReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 県域コンボリスト基本監視エリア取得DAOの呼出し（簡易しきい値用DAOと共用）
        ISelectDataAccessObject dao = new KanniThrhldWizComboGetEigyoKihonDAO(req.getUserId());
        List result = null;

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

        // サービスセンタコンボリスト基本監視エリア取得処理DAOの呼出し（簡易しきい値用DAOと共用）
        dao = new KanniThrhldWizComboGetScKihonDAO(req.getUserId());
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

        // フロアコンボリスト取得DAOの呼出し
        dao = new TaiouNoticeInfoWizComboGetStfoorDAO(req.getUserId());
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

        // 設備群コンボリスト取得DAOの呼出し（簡易しきい値用DAOと共用）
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

        // 設備種別群コンボリスト取得処理DAOの呼出し（簡易しきい値用DAOと共用）
        dao = new KanniThrhldWizComboGetSotisbtDAO(req.getUserId());

        // 結果を格納する
        result = (List) dao.select(conn, req);

        return result;
    }

    /**
     * <p>[概 要] 資産管理会社コンボリスト取得処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return result 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List comboGetSisnkai(DBConnection conn, OpeFstActSptComComboListGetReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        // メソッドの返却値格納領域
        List result = null;

        // 資産管理会社コンボリスト取得処理DAOの呼出し
        dao = new TaiouNoticeInfoWizComboGetSisnkaiDAO(req.getUserId());

        // 結果を格納する
        result = (List) dao.select(conn, req);

        return result;
    }

    /**
     * <p>[概 要] 対応分類コンボリスト取得処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return result 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List comboGetTaiobunrui(DBConnection conn, OpeFstActSptComComboListGetReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        // メソッドの返却値格納領域
        List result = null;

        // 対応分類コンボリスト取得処理DAOの呼出し
        dao = new TaiouNoticeInfoWizComboGetTaiobunruiDAO(req.getUserId());

        // 結果を格納する
        result = (List) dao.select(conn, req);

        return result;
    }

    /**
     * <p>[概 要] 警報種別コンボリスト取得処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return result 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List comboGetkeihousbt(DBConnection conn, OpeFstActSptComComboListGetReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        // メソッドの返却値格納領域
        List result = null;

        // 警報種別コンボリスト取得処理DAOの呼出し
        dao = new TaiouNoticeInfoWizComboGetKeihousbtDAO(req.getUserId());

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

        // ビル一覧リスト基本監視エリア取得DAOの呼出し（簡易しきい値用DAOと共用）
        dao = new KanniThrhldWizListGetKikibillKihonDAO(req.getUserId());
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

        // 設備・号器一覧リスト取得DAOの呼出し
        dao = new TaiouNoticeInfoWizListGetSotiDAO(req.getUserId());

        // 結果を格納する
        result = (List) dao.select(conn, req);

        return result;
    }

    /**
     * <p>[概 要] 警報内容（共通）一覧リスト取得処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return result 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List listGetKeihouNaiyoCom(DBConnection conn, OpeFstActSptComComboListGetReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        // メソッドの返却値格納領域
        List result = null;

        // 警報内容（共通）一覧リスト取得DAOの呼出し
        dao = new TaiouNoticeInfoWizListGetKeihouNaiyoComDAO(req.getUserId());

        // 結果を格納する
        result = (List) dao.select(conn, req);

        return result;
    }

    /**
     * <p>[概 要] 警報内容（ビル）一覧リスト取得処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return result 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List listGetKeihouNaiyoBill(DBConnection conn, OpeFstActSptComComboListGetReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        // メソッドの返却値格納領域
        List result = null;

        // 警報内容（ビル）一覧リスト取得DAOの呼出し
        dao = new TaiouNoticeInfoWizListGetKeihouNaiyoBillDAO(req.getUserId());

        // 結果を格納する
        result = (List) dao.select(conn, req);

        return result;
    }

    /**
     * <p>[概 要] 警報内容（装置）一覧リスト取得処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return result 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List listGetKeihouNaiyoSoti(DBConnection conn, OpeFstActSptComComboListGetReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // DAOの返却値格納領域
        ISelectDataAccessObject dao = null;
        // メソッドの返却値格納領域
        List result = null;

        // 警報内容（装置）一覧リスト取得DAOの呼出し
        dao = new TaiouNoticeInfoWizListGetKeihouNaiyoSotiDAO(req.getUserId());

        // 結果を格納する
        result = (List) dao.select(conn, req);

        return result;
    }

    /**
     * <p>[概 要] 条件展開一覧リスト取得処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @return result 結果パラメータ
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected List listGetJoukenTenkai(DBConnection conn, OpeFstActSptComComboListGetReqBO req)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // メソッドの返却値格納領域
        List result = new ArrayList();

        // 県域・SC取得DAO
        // DAOの返却値格納領域
        ISelectDataAccessObject dao = new TaiouNoticeInfoWizListGetJokenTenkaiDAO(req.getUserId());
        // 県域・SC取得DAOの呼出し
        List eigyoScResult = (List) dao.select(conn, req);

        // 結果リスト設定管理MAP
        Map scKanriMAP = new HashMap();

        // 県域リストにタイトル設定
        List eigyoList = new ArrayList();
        eigyoList.add("県域");
        // サービスセンタリストにタイトル設定
        List scList = new ArrayList();
        scList.add("サービスセンタ");

        // 県域支店名称、サービスセンタ名称、結果リスト設定管理MAPの設定
        // 取得したサービスセンタ数分ループ
        for (int i = 0; i < eigyoScResult.size(); i++) {
            TaiouNoticeInfoWizJokenTenkaiScNmListBO listBO
                = (TaiouNoticeInfoWizJokenTenkaiScNmListBO) eigyoScResult.get(i);

            // 結果リスト設定管理MAPに設定場所、CDを設定(タイトルがあるためi+1を設定)
            scKanriMAP.put(String.valueOf(listBO.getScCd()), String.valueOf(i + 1));
            // 県域リストに県域支店名称を設定
            eigyoList.add(listBO.getEigyoNm());
            // サービスセンタリストにサービスセンタ名称を設定
            scList.add(listBO.getScNm());
        }
        // 結果リストに県域支店名称(1行目)、サービスセンタ名称(2行目)を設定
        result.add(eigyoList);
        result.add(scList);

        List keihouNaiyoList = req.getKeihouNaiyoList();

        // 結果リストの警報件数初期化
        // 警報リスト数分ループ
        for (int i = 0; i < keihouNaiyoList.size(); i++) {
            OpeFstActSptComKeihouNaiyoListBO listBO = (OpeFstActSptComKeihouNaiyoListBO) keihouNaiyoList.get(i);
            List keihouList = new ArrayList();
            // 警報リストに警報内容名称を設定
            keihouList.add(listBO.getKeihouNm());
            // サービスセンタ数分ループ
            for (int j = 0; j < eigyoScResult.size(); j++) {
                // 0件で初期化
                keihouList.add("0");
            }
            // 結果リストに警報リストを設定
            result.add(keihouList);
        }

        // ==============================
        // 地気変化通知の処理を呼出す
        // ==============================
        chikiProc(conn, req, scKanriMAP, result);
        // ==============================
        // 時間しきい値1の処理を呼出す
        // ==============================
        time1Proc(conn, req, scKanriMAP, result);
        // ==============================
        // 時間しきい値2の処理を呼出す
        // ==============================
        time2Proc(conn, req, scKanriMAP, result);
        // ==============================
        // 計測しきい値上限の処理を呼出す
        // ==============================
        keisokuMaxProc(conn, req, scKanriMAP, result);
        // ==============================
        // 計測しきい値下限の処理を呼出す
        // ==============================
        keisokuMinProc(conn, req, scKanriMAP, result);
        // ==============================
        // マクロ警報の処理を呼出す
        // ==============================
        macroProc(conn, req, scKanriMAP, result);
        // ==============================
        // 警報種別通信異常以外の処理を呼出す
        // ==============================
        nonTroubleProc(conn, req, scKanriMAP, result);
        // ==============================
        // 警報種別通信異常の処理を呼出す
        // ==============================
        troubleProc(conn, req, scKanriMAP, result);

        return result;
    }

    /**
     * <p>[概 要] 地気変化通知処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @param scKanriMAP マップ
     * @param result 処理結果
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void chikiProc(DBConnection conn, OpeFstActSptComComboListGetReqBO req, Map scKanriMAP, List result)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        boolean getFlg = false;
        // DAO要求用警報リスト
        List reqKeihouList = req.getKeihouNaiyoList();
        List tenkaiKeihouList = new ArrayList();

        // 警報内容一覧リスト数分ループ（件数取得）
        for (int i = 0; i < reqKeihouList.size(); i++) {

            // 警報内容
            OpeFstActSptComKeihouNaiyoListBO listBO = (OpeFstActSptComKeihouNaiyoListBO) reqKeihouList.get(i);

            // 警報内容CDが未設定以外、且つ、警報識別CDが1（地気変化通知）の場合
            if (listBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW
                    && listBO.getKeihouSibtCd() == KeihoSibtCdConstants.CHANGE_GROUND) {

                // DAO要求用警報リスト設定
                tenkaiKeihouList.add(listBO);
                getFlg = true;
            }
        }
        if (!getFlg) {
            return;
        }
        // マップ情報設定処理の呼出し
        contSet(conn, req, scKanriMAP, result, tenkaiKeihouList);
    }

    /**
     * <p>[概 要] 時間しきい値1処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @param scKanriMAP マップ
     * @param result 処理結果
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void time1Proc(DBConnection conn, OpeFstActSptComComboListGetReqBO req, Map scKanriMAP, List result)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        boolean getFlg = false;
        // DAO要求用警報リスト
        List reqKeihouList = req.getKeihouNaiyoList();
        List tenkaiKeihouList = new ArrayList();

        // 警報内容一覧リスト数分ループ（件数取得）
        for (int i = 0; i < reqKeihouList.size(); i++) {

            // 警報内容
            OpeFstActSptComKeihouNaiyoListBO listBO = (OpeFstActSptComKeihouNaiyoListBO) reqKeihouList.get(i);

            // 警報内容CDが未設定以外、且つ、警報識別CDが3（時間しきい値）、且つ、警報識別詳細CDが5（時間しきい値1）の場合
            if (listBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW
                    && listBO.getKeihouSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD
                    && listBO.getKeihouSistCd() == KeihoSistCdConstants.TIME_THRHID1) {

                // DAO要求用警報リスト設定
                tenkaiKeihouList.add(listBO);
                getFlg = true;
            }
        }
        if (!getFlg) {
            return;
        }
        // マップ情報設定処理の呼出し
        contSet(conn, req, scKanriMAP, result, tenkaiKeihouList);
    }

    /**
     * <p>[概 要] 時間しきい値2処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @param scKanriMAP マップ
     * @param result 処理結果
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void time2Proc(DBConnection conn, OpeFstActSptComComboListGetReqBO req, Map scKanriMAP, List result)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        boolean getFlg = false;
        // DAO要求用警報リスト
        List reqKeihouList = req.getKeihouNaiyoList();
        List tenkaiKeihouList = new ArrayList();

        // 警報内容一覧リスト数分ループ（件数取得）
        for (int i = 0; i < reqKeihouList.size(); i++) {

            // 警報内容
            OpeFstActSptComKeihouNaiyoListBO listBO = (OpeFstActSptComKeihouNaiyoListBO) reqKeihouList.get(i);

            // 警報内容CDが未設定以外、且つ、警報識別CDが3（時間しきい値）、且つ、警報識別詳細CDが6（時間しきい値2）の場合
            if (listBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW
                    && listBO.getKeihouSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD
                    && listBO.getKeihouSistCd() == KeihoSistCdConstants.TIME_THRHID2) {

                // DAO要求用警報リスト設定
                tenkaiKeihouList.add(listBO);
                getFlg = true;
            }
        }
        if (!getFlg) {
            return;
        }
        // マップ情報設定処理の呼出し
        contSet(conn, req, scKanriMAP, result, tenkaiKeihouList);
    }

    /**
     * <p>[概 要] 計測しきい値上限処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @param scKanriMAP マップ
     * @param result 処理結果
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void keisokuMaxProc(DBConnection conn, OpeFstActSptComComboListGetReqBO req, Map scKanriMAP, List result)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        boolean getFlg = false;
        // DAO要求用警報リスト
        List reqKeihouList = req.getKeihouNaiyoList();
        List tenkaiKeihouList = new ArrayList();

        // 警報内容一覧リスト数分ループ（件数取得）
        for (int i = 0; i < reqKeihouList.size(); i++) {

            // 警報内容
            OpeFstActSptComKeihouNaiyoListBO listBO = (OpeFstActSptComKeihouNaiyoListBO) reqKeihouList.get(i);

            // 警報内容CDが未設定以外、且つ、警報識別CDが2（計測しきい値）、且つ、警報識別詳細CDが1（計測しきい値上限）の場合
            if (listBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW
                    && listBO.getKeihouSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                    && listBO.getKeihouSistCd() == KeihoSistCdConstants.MONITOR_MAX) {

                // DAO要求用警報リスト設定
                tenkaiKeihouList.add(listBO);
                getFlg = true;
            }
        }
        if (!getFlg) {
            return;
        }
        // マップ情報設定処理の呼出し
        contSet(conn, req, scKanriMAP, result, tenkaiKeihouList);
    }

    /**
     * <p>[概 要] 計測しきい値下限処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @param scKanriMAP マップ
     * @param result 処理結果
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void keisokuMinProc(DBConnection conn, OpeFstActSptComComboListGetReqBO req, Map scKanriMAP, List result)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        boolean getFlg = false;
        // DAO要求用警報リスト
        List reqKeihouList = req.getKeihouNaiyoList();
        List tenkaiKeihouList = new ArrayList();

        // 警報内容一覧リスト数分ループ（件数取得）
        for (int i = 0; i < reqKeihouList.size(); i++) {

            // 警報内容
            OpeFstActSptComKeihouNaiyoListBO listBO = (OpeFstActSptComKeihouNaiyoListBO) reqKeihouList.get(i);

            // 警報内容CDが未設定以外、且つ、警報識別CDが2（計測しきい値）、且つ、警報識別詳細CDが2（計測しきい値下限）の場合
            if (listBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW
                    && listBO.getKeihouSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                    && listBO.getKeihouSistCd() == KeihoSistCdConstants.MONITOR_MIN) {

                // DAO要求用警報リスト設定
                tenkaiKeihouList.add(listBO);
                getFlg = true;
            }
        }
        if (!getFlg) {
            return;
        }
        // マップ情報設定処理の呼出し
        contSet(conn, req, scKanriMAP, result, tenkaiKeihouList);
    }

    /**
     * <p>[概 要] マクロ警報処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @param scKanriMAP マップ
     * @param result 処理結果
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void macroProc(DBConnection conn, OpeFstActSptComComboListGetReqBO req, Map scKanriMAP, List result)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        boolean getFlg = false;
        // DAO要求用警報リスト
        List reqKeihouList = req.getKeihouNaiyoList();
        List tenkaiKeihouList = new ArrayList();

        // 警報内容一覧リスト数分ループ（件数取得）
        for (int i = 0; i < reqKeihouList.size(); i++) {

            // 警報内容
            OpeFstActSptComKeihouNaiyoListBO listBO = (OpeFstActSptComKeihouNaiyoListBO) reqKeihouList.get(i);

            // 警報内容CDが未設定以外、且つ、警報識別CDが4（マクロ警報）の場合
            if (listBO.getKeihouCd() != TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW
                    && listBO.getKeihouSibtCd() == KeihoSibtCdConstants.MACRO) {

                // DAO要求用警報リスト設定
                tenkaiKeihouList.add(listBO);
                getFlg = true;
            }
        }
        if (!getFlg) {
            return;
        }
        // マップ情報設定処理の呼出し
        contSet(conn, req, scKanriMAP, result, tenkaiKeihouList);
    }

    /**
     * <p>[概 要] 通信異常以外処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @param scKanriMAP マップ
     * @param result 処理結果
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void nonTroubleProc(DBConnection conn, OpeFstActSptComComboListGetReqBO req, Map scKanriMAP, List result)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        boolean getFlg = false;
        // DAO要求用警報リスト
        List reqKeihouList = req.getKeihouNaiyoList();
        List tenkaiKeihouList = new ArrayList();

        // 警報内容一覧リスト数分ループ（件数取得）
        for (int i = 0; i < reqKeihouList.size(); i++) {

            // 警報内容
            OpeFstActSptComKeihouNaiyoListBO listBO = (OpeFstActSptComKeihouNaiyoListBO) reqKeihouList.get(i);

            // 警報内容CDが未設定、且つ、警報種別CDが3（通信異常以外）の場合
            if (listBO.getKeihouCd() == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW
                    && listBO.getKeihousbtCd() != KeihouSbtCdConstants.COMM_TROUBLE) {

                // DAO要求用警報リスト設定
                tenkaiKeihouList.add(listBO);
                getFlg = true;
            }
        }
        if (!getFlg) {
            return;
        }
        // マップ情報設定処理の呼出し
        contSet(conn, req, scKanriMAP, result, tenkaiKeihouList);
    }

    /**
     * <p>[概 要] 通信異常処理</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @param scKanriMAP マップ
     * @param result 処理結果
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void troubleProc(DBConnection conn, OpeFstActSptComComboListGetReqBO req, Map scKanriMAP, List result)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        boolean getFlg = false;
        // DAO要求用警報リスト
        List reqKeihouList = req.getKeihouNaiyoList();
        List tenkaiKeihouList = new ArrayList();

        // 警報内容一覧リスト数分ループ（件数取得）
        for (int i = 0; i < reqKeihouList.size(); i++) {

            // 警報内容
            OpeFstActSptComKeihouNaiyoListBO listBO = (OpeFstActSptComKeihouNaiyoListBO) reqKeihouList.get(i);

            // 警報内容CDが未設定、且つ、警報種別CDが3（通信異常）の場合
            if (listBO.getKeihouCd() == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW
                    && listBO.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE) {

                // DAO要求用警報リスト設定
                tenkaiKeihouList.add(listBO);
                getFlg = true;
            }
        }
        if (!getFlg) {
            return;
        }
        // マップ情報設定処理の呼出し
        contSet(conn, req, scKanriMAP, result, tenkaiKeihouList);
    }

    /**
     * <p>[概 要] マップ情報設定処理（内部で共通的に使用するメソッド）</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req 要求パラメータ
     * @param scKanriMAP マップ
     * @param result 処理結果
     * @param tenkaiKeihouList 警報内容一覧リスト
     * @throws SQLException DBアクセスエラー
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void contSet(DBConnection conn, OpeFstActSptComComboListGetReqBO req,
                                         Map scKanriMAP, List result, List tenkaiKeihouList)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 要求パラメータ設定
        OpeFstActSptComComboListGetReqBO  tenkaiReq = new OpeFstActSptComComboListGetReqBO();
        // 装置群CD（共通設定項目）
        tenkaiReq.getKeyEnData().setSotignCdw(req.getKeyEnData().getSotignCdw());
        // 装置種別群CD（共通設定項目）
        tenkaiReq.getKeyEnData().setSotisbtCdw(req.getKeyEnData().getSotisbtCdw());
        // 装置資産管理会社CD（共通設定項目）
        tenkaiReq.getKeyEnData().setSisnkaiSotCdw(req.getKeyEnData().getSisnkaiSotCdw());
        // ビル資産管理会社CD（共通設定項目）
        tenkaiReq.getKeyEnData().setSisnkaiBillCdw(req.getKeyEnData().getSisnkaiBillCdw());
        // 選択OPC
        tenkaiReq.setOpcSbtCd(req.getOpcSbtCd());
        // 警報内容一覧リスト
        tenkaiReq.setKeihouNaiyoList(tenkaiKeihouList);

        // 条件展開警報件数取得DAOの呼出し
        ISelectDataAccessObject dao = new TaiouNoticeInfoWizListGetJokenTenkaiCountDAO(req.getUserId());
        List tenkaiResList = (List) dao.select(conn, tenkaiReq);

        // ①DAO取得結果数分ループ
        for (int j = 0; j < tenkaiResList.size(); j++) {
            // DAOの取得結果を格納
            TaiouNoticeInfoWizJokenTenkaiScCntListBO tenkaiBO
            = (TaiouNoticeInfoWizJokenTenkaiScCntListBO) tenkaiResList.get(j);

            // ②警報リスト取得結果数分ループ
            List reqKeihouList = req.getKeihouNaiyoList();
            for (int k = 0; k < reqKeihouList.size(); k++) {
                OpeFstActSptComKeihouNaiyoListBO reqKeihouBO
                = (OpeFstActSptComKeihouNaiyoListBO) reqKeihouList.get(k);

                // ②警報内容CDと①警報内容CDが等しい、且つ、②警報種別CDと①警報種別CDが等しい
                // または、(②警報内容CDと①警報内容CDが等しい、且つ、②警報種別CDが未設定、且つ、①警報種別CDが未設定))の場合
                if ((reqKeihouBO.getKeihouCd() == tenkaiBO.getKeihouCd()
                        && ((reqKeihouBO.getKeihousbtCd() == tenkaiBO.getKeihouSbtCd())
                                ||  (reqKeihouBO.getKeihousbtCd()
                                        == TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW)))) {

                    // 結果リストに警報件数設定
                    int index = Integer.parseInt(scKanriMAP.get(String.valueOf(tenkaiBO.getScCd())).toString());
                    List resultList = (List) result.get(TENKAI_OFFSET + k);
                    long cnt = Long.valueOf(resultList.get(index).toString()).longValue();
                    cnt = cnt + tenkaiBO.getCount();
                    // 結果リストの設定（削除・追加）
                    resultList.remove(index);
                    resultList.add(index, String.valueOf(cnt));
                }
            }
        }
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
 * $Log: TaiouNoticeInfoWizComboListGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
