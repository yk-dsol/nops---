package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.coresssharesrch;

import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SophiaRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.CoressShareSrchReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.CoressShareSrchResBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.coresssharesrch.CoressShareSrchResDataBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.CoressShareSrchSophiaReqBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.CoressShareSrchSophiaResBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.CoressShareSrchSophiaResDataBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.ISupportSearchRMI;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応先検索の対応先一覧情報取得用ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/01 CWK2-0297 SI4 対応により追加。 </p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/01 森 美也子 CWK2-00297 SI4 対応
 */
public final class CoressShareSrchBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CoressShareSrchBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "対応先一覧情報取得用BC";

    /**
     * 検索タイプ コンボボックスの場合です。
     */
    private static final int COMBO_SRCH = 1;

    /**
     * 検索タイプ 連絡先名称指定の場合です。
     */
    private static final int NM_SRCH = 2;

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CoressShareSrchBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public CoressShareSrchBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 対応先情報を取得します。</p>
     * <p>[詳 細] お客様(設備)およびメーカの場合は、非監視装置の設備IDを取得します。<br>
     *            他の連絡先区分ではRMIで設備管理システムに直接パラメータを渡します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        //コネクションを取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
        // CS間リクエストメッセージの取得
        CoressShareSrchReqBO req = (CoressShareSrchReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // CS間レスポンスメッセージの生成
        CoressShareSrchResBO res = new CoressShareSrchResBO(req);
        // CS間レスポンスメッセージの格納
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        try {
            // コンボ検索の場合
            if (COMBO_SRCH == req.getPattern()) {

                // お客様(設備)およびメーカの場合は非監視エリアの設備情報を取得します。
                if (SophiaRenrakuKbnCdConstants.CUSTOMER == req.getRenrakuKbn()
                        && req.getFloorCd() != NullValueConstants.INT_NULL
                 || SophiaRenrakuKbnCdConstants.MAKER == req.getRenrakuKbn()) {

                    // 非監視エリアの設備情報取得処理オブジェクトの作成
                    CoressShareSrchSetubiInfoGetDAO dao =
                        new CoressShareSrchSetubiInfoGetDAO(req.getUserId());

                    // 非監視エリアの設備情報を取得します。
                    Collection setubiInfo = dao.select(conn, req);

                    // 設備管理システムへ対応先情報を取得します。
                    getSophiaRenInfoComboSrch(req, res, setubiInfo);

                // 他の場合は非監視エリアの設備情報を取得せず、対応先情報を取得します。
                } else {

                    // 設備管理システムへ対応先情報を取得します。
                    getSophiaRenInfoComboSrch(req, res);
                }

            // 名称検索の場合
            } else if (NM_SRCH == req.getPattern()) {

                // 設備管理システムへ対応先情報を取得します。
                getSophiaRenInfoNmSrch(req, res);
            }

            // 処理が正常に終了
            res.setProcessResult(ProcessResultConstants.NORMAL);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 対応先情報を取得します。</p>
     * <p>[詳 細] 設備管理システムへアクセスするためのパラメータを設定し、<br>
     *            設備管理システムから対応先情報を取得します。</p>
     * <p>[備 考] コンボボックス用の検索メソッドです。</p>
     * @param req リクエストオブジェクト
     * @param res レスポンスオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void getSophiaRenInfoComboSrch(CoressShareSrchReqBO req, CoressShareSrchResBO res)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 設備管理システムへアクセスするリクエストパラメータを設定します。
        CoressShareSrchSophiaReqBO sreq = setComboSrchSophiaReqParam(req);

        // 設備管理システムから対応先情報を取得します。
        CoressShareSrchSophiaResBO sres = callSophiaRenInfo(sreq);

        // 設備管理システムから取得したパラメータをC/S間パラメータへ設定します。
        editResParam(res, sres);
    }

    /**
     * <p>[概 要] 対応先情報を取得します。</p>
     * <p>[詳 細] 設備管理システムへアクセスするためのパラメータを設定し、<br>
     *            設備管理システムから対応先情報を取得します。</p>
     * <p>[備 考] 連絡先区分がお客様(設備)およびメーカの場合のみ使用します。<br>
     *            コンボボックス用の検索メソッドです。</p>
     * @param req リクエストオブジェクト
     * @param res レスポンスオブジェクト
     * @param setubiInfo 非監視設備情報
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void getSophiaRenInfoComboSrch(CoressShareSrchReqBO req, CoressShareSrchResBO res, Collection setubiInfo)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 設備IDが存在する場合のみ設定します。
        if (setubiInfo.size() > 0) {
            // 設備ID設定用オブジェクトを作成
            String[] setubiId = new String[setubiInfo.size()];

            Iterator it = setubiInfo.iterator();

            // 設備IDオブジェクトに取得したパラメータを設定します。
            for (int i = 0; i < setubiId.length; i++) {
                String newSetubiId = (String) it.next();
                setubiId[i] = newSetubiId;
                if (MHH.isDebug()) {
                    MHH.debug("setubiId[" + i + "]= " + setubiId[i]);
                }
            }

            // 設備IDをリクエスト情報に設定します。
            req.setSetubiId(setubiId);
        }

        // 設備ID以外のパラメータを設定し、対応先情報を取得します。
        getSophiaRenInfoComboSrch(req, res);
    }

    /**
     * <p>[概 要] 対応先情報を取得します。</p>
     * <p>[詳 細] 設備管理システムへアクセスするためのパラメータを設定し、<br>
     *            設備管理システムから対応先情報を取得します。</p>
     * <p>[備 考] 名称検索用の検索メソッドです。</p>
     * @param req リクエストオブジェクト
     * @param res レスポンスオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void getSophiaRenInfoNmSrch(CoressShareSrchReqBO req, CoressShareSrchResBO res)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 設備管理システムへアクセスするリクエストパラメータを設定します。
        CoressShareSrchSophiaReqBO sreq = setNmSrchSophiaReqParam(req);

        // 設備管理システムから対応先情報を取得します。
        CoressShareSrchSophiaResBO sres = callSophiaRenInfo(sreq);

        // 設備管理システムから取得したパラメータをC/S間パラメータへ設定します。
        editResParam(res, sres);
    }

    /**
     * <p>[概 要] 設備管理システムリクエスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] コンボ検索用のメソッドです。</p>
     * @param req リクエストオブジェクト
     * @return CoressShareSrchSophiaReqBO 設備管理システムリクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private CoressShareSrchSophiaReqBO setComboSrchSophiaReqParam(CoressShareSrchReqBO req)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 設備管理システムへアクセスするリクエストパラメータを設定します。
        CoressShareSrchSophiaReqBO sreq = new CoressShareSrchSophiaReqBO();
        if (req.getSotiId() != null) {
            sreq.setSotiId(req.getSotiId());
            sreq.setSetubiId(req.getSetubiId());
        } else if (req.getFloorCd() != NullValueConstants.INT_NULL) {
            sreq.setBillId(req.getBillId());
            sreq.setFloorCd(req.getFloorCd());
            sreq.setSetubiId(req.getSetubiId());
        } else if (req.getBillId() != null) {
            sreq.setBillId(req.getBillId());
        } else if (req.getScCd() != NullValueConstants.INT_NULL) {
            sreq.setScCd(req.getScCd());
        } else if (req.getEigyoCd() != NullValueConstants.INT_NULL) {
            sreq.setEigyoCd(req.getEigyoCd());
        } else if (req.getSitenCd() != NullValueConstants.INT_NULL) {
            sreq.setSitenCd(req.getSitenCd());
        }

        sreq.setOpcSbtCd(req.getOpcSbtCd());
        sreq.setPattern(req.getPattern());
        sreq.setRenrakuKbn(req.getRenrakuKbn());

        return sreq;
    }

    /**
     * <p>[概 要] 設備管理システムリクエスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 名称検索用の検索メソッドです。</p>
     * @param req リクエストオブジェクト
     * @return CoressShareSrchSophiaReqBO 設備管理システムリクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private CoressShareSrchSophiaReqBO setNmSrchSophiaReqParam(CoressShareSrchReqBO req)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 設備管理システムへアクセスするリクエストパラメータを設定します。
        CoressShareSrchSophiaReqBO sreq = new CoressShareSrchSophiaReqBO();

        // 連絡名称を設定(名称検索用)
        sreq.setRenrakuNm(req.getRenrakuNm());
        sreq.setTelNum(req.getTelNo());
        sreq.setOpcSbtCd(req.getOpcSbtCd());
        sreq.setPattern(req.getPattern());
        sreq.setRenrakuKbn(req.getRenrakuKbn());
        sreq.setKokyakuKbn(req.getKokyakuKbn());

        return sreq;
    }

    /**
     * <p>[概 要] 対応先情報を取得します。</p>
     * <p>[詳 細] 設備管理システムへアクセスするためのパラメータを設定し、<br>
     *            設備管理システムから対応先情報を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sreq 設備管理システムリクエストオブジェクト
     * @return 設備管理システムレスポンスオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private CoressShareSrchSophiaResBO callSophiaRenInfo(CoressShareSrchSophiaReqBO sreq)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 設備管理システムレスポンスパラメータ
        CoressShareSrchSophiaResBO sres = new CoressShareSrchSophiaResBO();

        try {
            // リモートオブジェクトの取得
            ISupportSearchRMI obj =
                (ISupportSearchRMI)getRemoteObject(ISupportSearchRMI.BIND_NAME);
            sres = (CoressShareSrchSophiaResBO)obj.getData(sreq, sres);
            if (MHH.isDebug()) {
                MHH.debug("処理結果" + sres.getProcessResult());
            }
        } catch (RemoteException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return sres;
    }

    /**
     * <p>[概 要] 設備管理システムで取得した情報をC/S間メッセージに移します。</p>
     * <p>[詳 細] 設備管理システムでのエラーはthrowされず、returnされて戻ります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param res C/Sレスポンスオブジェクト
     * @param sres 設備管理システムレスポンスオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void editResParam(CoressShareSrchResBO res, CoressShareSrchSophiaResBO sres)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 設備管理システムレスポンス情報ををC/S間レスポンス情報へ移します。
        // 処理結果がエラーの場合
        if (ProcessResultConstants.ERROR.equals(sres.getProcessResult())) {
            res.setDialogMessageId(sres.getDialogMessageId());
            res.setDialogMessage(sres.getDialogMessage());
            res.setProcessResult(sres.getProcessResult());
            throw new EscapeBusinessComponentException();
        } else {
            CoressShareSrchResDataBO[] aryResData =
                new CoressShareSrchResDataBO[sres.getCoressShareSrchSophiaResDataBO().length];

            CoressShareSrchSophiaResDataBO[] result = sres.getCoressShareSrchSophiaResDataBO();

            for (int i = 0; i < aryResData.length; i++) {
                CoressShareSrchResDataBO resData = new CoressShareSrchResDataBO();

                resData.setKaisyaNm(result[i].getKaisyaNm());       // 連絡先(会社名)
                resData.setRenrakuNm(result[i].getRenrakuNm());     // 連絡先(部署)
                resData.setTantoNm(result[i].getTantoNm());         // 連絡先(担当者)
                resData.setTel(result[i].getTel());                 // 電話番号
                resData.setMail(result[i].getMail());               // メールアドレス
                resData.setFax(result[i].getFax());                 // FAX番号
                resData.setPokebellTel(result[i].getPokebellTel()); // ポケベル番号
                resData.setBillNm(result[i].getBillNm());           // ビル名称
                resData.setRenrakuTel(result[i].getRenrakuTel());   // 連絡電話番号
                resData.setKokyakuId(result[i].getKokyakuId());     // 顧客ID
                resData.setCustomerNm(result[i].getCustomerNm());   // 会社（お客様）
                resData.setBusyoNm(result[i].getBusyoNm());         // 部署名

                aryResData[i] = resData;
            }
            res.setCoressShareSrchResDataBO(aryResData);
        }
    }

    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: CoressShareSrchBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */