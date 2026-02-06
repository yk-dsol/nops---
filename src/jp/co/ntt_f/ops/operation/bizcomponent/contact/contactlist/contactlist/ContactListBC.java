package jp.co.ntt_f.ops.operation.bizcomponent.contact.contactlist.contactlist;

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
import jp.co.ntt_f.ops.message.cs.contact.contactlist.contactlist.ContactListReqBO;
import jp.co.ntt_f.ops.message.cs.contact.contactlist.contactlist.ContactListResBO;
import jp.co.ntt_f.ops.message.cs.contact.contactlist.contactlist.ContactListResDataBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.ContactListSophiaReqBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.ContactListSophiaResBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.ContactListSophiaResDataBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.support.IContactListRMI;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 連絡先一覧のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/23 CWK2-0134 SI4 対応
 *            2006/06/15 CWK2-0297 SI4 対応
 *            2006/07/27 CWK2-0019 MA 対応 </p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/23 武正 貴嗣 CWK2-0134 SI4 対応
 * @author 2006/06/15 武正 貴嗣 CWK2-0297 SI4 対応
 * @author 2006/07/27 武正 貴嗣 CWK2-0019 MA  対応
 */
public final class ContactListBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ContactListBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "連絡先一覧機能連絡先情報取得ロジック";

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
        MessageHandlerUtil.getMessageHandlingHelper(ContactListBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public ContactListBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 連絡先情報を取得します。</p>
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
        ContactListReqBO req = (ContactListReqBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // CS間レスポンスメッセージの生成
        ContactListResBO res = new ContactListResBO(req);
        // CS間レスポンスメッセージの格納
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        try {
            // コンボ検索の場合
            if (COMBO_SRCH == req.getSrchTyp()) {

                // お客様(設備)およびメーカの場合は非監視エリアの設備情報を取得します。
                if (SophiaRenrakuKbnCdConstants.CUSTOMER == req.getRenrakuKbn()
                        && req.getFloorCd() != NullValueConstants.INT_NULL
                 || SophiaRenrakuKbnCdConstants.MAKER == req.getRenrakuKbn()) {

                    // 非監視エリアの設備情報取得処理オブジェクトの作成
                    ContactListSetubiInfoGetDAO dao = new ContactListSetubiInfoGetDAO(req.getUserId());

                    // 非監視エリアの設備情報を取得します。
                    Collection setubiInfo = dao.select(conn, req);

                    // 設備管理システムへ連絡先情報を取得します。
                    getSophiaRenInfoComboSrch(req, res, setubiInfo);

                // 他の場合は非監視エリアの設備情報を取得せず、連絡先情報を取得します。
                } else {

                    // 設備管理システムへ連絡先情報を取得します。
                    getSophiaRenInfoComboSrch(req, res);
                }

            // 名称検索の場合
            } else if (NM_SRCH == req.getSrchTyp()) {

                // 設備管理システムへ連絡先情報を取得します。
                getSophiaRenInfoNmSrch(req, res);
            }

            // 処理が正常に終了
            res.setProcessResult(ProcessResultConstants.NORMAL);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 連絡先情報を取得します。</p>
     * <p>[詳 細] 設備管理システムへアクセスするためのパラメータを設定し、<br>
     *            設備管理システムから連絡先情報を取得します。</p>
     * <p>[備 考] コンボボックス用の検索メソッドです。</p>
     * @param req リクエストオブジェクト
     * @param res レスポンスオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void getSophiaRenInfoComboSrch(ContactListReqBO req, ContactListResBO res)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 設備管理システムへアクセスするリクエストパラメータを設定します。
        ContactListSophiaReqBO sreq = setComboSrchSophiaReqParam(req);

        // 設備管理システムから連絡先情報を取得します。
        ContactListSophiaResBO sres = callSophiaRenInfo(sreq);

        // 設備管理システムから取得したパラメータをC/S間パラメータへ設定します。
        editResParam(res, sres);
    }

    /**
     * <p>[概 要] 連絡先情報を取得します。</p>
     * <p>[詳 細] 設備管理システムへアクセスするためのパラメータを設定し、<br>
     *            設備管理システムから連絡先情報を取得します。</p>
     * <p>[備 考] 連絡先区分がお客様(設備)およびメーカの場合のみ使用します。<br>
     *            コンボボックス用の検索メソッドです。</p>
     * @param req リクエストオブジェクト
     * @param res レスポンスオブジェクト
     * @param setubiInfo 非監視設備情報
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void getSophiaRenInfoComboSrch(ContactListReqBO req, ContactListResBO res, Collection setubiInfo)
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
            }

            // 設備IDをリクエスト情報に設定します。
            req.setSetubiId(setubiId);
        }

        // 設備ID以外のパラメータを設定し、連絡先情報を取得します。
        getSophiaRenInfoComboSrch(req, res);
    }

    /**
     * <p>[概 要] 連絡先情報を取得します。</p>
     * <p>[詳 細] 設備管理システムへアクセスするためのパラメータを設定し、<br>
     *            設備管理システムから連絡先情報を取得します。</p>
     * <p>[備 考] 名称検索用の検索メソッドです。</p>
     * @param req リクエストオブジェクト
     * @param res レスポンスオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void getSophiaRenInfoNmSrch(ContactListReqBO req, ContactListResBO res)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 設備管理システムへアクセスするリクエストパラメータを設定します。
        ContactListSophiaReqBO sreq = setNmSrchSophiaReqParam(req);

        // 設備管理システムから連絡先情報を取得します。
        ContactListSophiaResBO sres = callSophiaRenInfo(sreq);

        // 設備管理システムから取得したパラメータをC/S間パラメータへ設定します。
        editResParam(res, sres);
    }

    /**
     * <p>[概 要] 設備管理システムリクエスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] コンボ検索用のメソッドです。</p>
     * @param req リクエストオブジェクト
     * @return ContactListSophiaReqBO 設備管理システムリクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private ContactListSophiaReqBO setComboSrchSophiaReqParam(ContactListReqBO req)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 設備管理システムへアクセスするリクエストパラメータを設定します。
        ContactListSophiaReqBO sreq = new ContactListSophiaReqBO();

        if (req.getSotiId() != null) {
            sreq.setSotiId(req.getSotiId());
            sreq.setSetubiId(req.getSetubiId());
        } else if (req.getFloorCd() != NullValueConstants.INT_NULL) {
            sreq.setBillId(req.getBillId());
            sreq.setFloorCd(req.getFloorCd());
            // CWK2-0297 SI4 追加行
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
        sreq.setSrchTyp(req.getSrchTyp());
        sreq.setRenrakuKbn(req.getRenrakuKbn());

        return sreq;
    }

    /**
     * <p>[概 要] 設備管理システムリクエスト情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 名称検索用の検索メソッドです。</p>
     * @param req リクエストオブジェクト
     * @return ContactListSophiaReqBO 設備管理システムリクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private ContactListSophiaReqBO setNmSrchSophiaReqParam(ContactListReqBO req)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 設備管理システムへアクセスするリクエストパラメータを設定します。
        ContactListSophiaReqBO sreq = new ContactListSophiaReqBO();

        // 連絡名称を設定(名称検索用)
        sreq.setRenrakuNm(req.getRenrakuNm());
        sreq.setOpcSbtCd(req.getOpcSbtCd());
        sreq.setSrchTyp(req.getSrchTyp());
        sreq.setRenrakuKbn(req.getRenrakuKbn());

        return sreq;
    }

    /**
     * <p>[概 要] 連絡先情報を取得します。</p>
     * <p>[詳 細] 設備管理システムへアクセスするためのパラメータを設定し、<br>
     *            設備管理システムから連絡先情報を取得します。</p>
     * <p>[備 考] 名称検索用の検索メソッドです。</p>
     * @param sreq 設備管理システムリクエストオブジェクト
     * @return 設備管理システムレスポンスオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private ContactListSophiaResBO callSophiaRenInfo(ContactListSophiaReqBO sreq)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 設備管理システムレスポンスパラメータ
        ContactListSophiaResBO sres = new ContactListSophiaResBO();

        try {
            // リモートオブジェクトの取得
            IContactListRMI obj = (IContactListRMI)getRemoteObject(IContactListRMI.BIND_NAME);
            sres = (ContactListSophiaResBO)obj.getData(sreq, sres);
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
    private void editResParam(ContactListResBO res, ContactListSophiaResBO sres)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 設備管理システムレスポンス情報ををC/S間レスポンス情報へ移します。
        // 処理結果がエラーの場合
        if (ProcessResultConstants.ERROR.equals(sres.getProcessResult())) {
            res.setDialogMessageId(sres.getDialogMessageId());
            res.setDialogMessage(sres.getDialogMessage());
            res.setProcessResult(sres.getProcessResult());
            throw new EscapeBusinessComponentException();
        } else {
            ContactListResDataBO[] aryResData =
                new ContactListResDataBO[sres.getContactListSophiaResDataBO().length];

            ContactListSophiaResDataBO[] result = sres.getContactListSophiaResDataBO();

            for (int i = 0; i < aryResData.length; i++) {
                ContactListResDataBO resData = new ContactListResDataBO();

                resData.setRenrakuKey(result[i].getRenrakuKey());   // 連絡先KEY
                resData.setRenrakuKbn(result[i].getRenrakuKbn());   // 連絡先区分
                resData.setKaisyaCd(result[i].getKaisyaCd());       // 連絡先(会社CD)
                resData.setKaisyaNm(result[i].getKaisyaNm());       // 連絡先(会社名)
                resData.setRenrakuNm(result[i].getRenrakuNm());     // 連絡先(部署)
                resData.setTantoNm(result[i].getTantoNm());         // 連絡先(担当者)
                resData.setTel1(result[i].getTel1());               // 電話番号(会社昼間)
                resData.setTel2(result[i].getTel2());               // 電話番号(会社夜間)
                resData.setTel3(result[i].getTel3());               // 電話番号(携帯)
                resData.setTantoTel(result[i].getTantoTel());       // 電話番号(自宅)
                resData.setFax(result[i].getFax());                 // FAX番号
                resData.setPokebellTel(result[i].getPokebellTel()); // ポケベル番号
                resData.setMail1(result[i].getMail1());             // メールアドレス(会社)
                resData.setMail2(result[i].getMail2());             // メールアドレス(携帯)
                resData.setMail3(result[i].getMail3());             // メールアドレス(自宅)
                resData.setAddress(result[i].getAddress());         // 所在地
                resData.setKiji(result[i].getKiji());               // 記事
                resData.setGoods(result[i].getGoods());             // 取扱物品
                resData.setTyoutatuTm(result[i].getTyoutatuTm());   // 調達時間
                resData.setTokkiKiji(result[i].getTokkiKiji());     // 特記事項
                resData.setSitenCd(result[i].getSitenCd());         // ブロック支店CD
                resData.setSitenCdEx(result[i].getSitenCdEx());     // ブロック支店CD(-?対応)
                resData.setSitenNm(result[i].getSitenNm());         // ブロック支店名称
                resData.setEigyoCd(result[i].getEigyoCd());         // 県域支店CD
                resData.setEigyoCdEx(result[i].getEigyoCdEx());     // 県域支店CD(-?対応)
                resData.setEigyoNm(result[i].getEigyoNm());         // 県域支店名称
                resData.setScCd(result[i].getScCd());               // サービスセンタCD
                resData.setScCdEx(result[i].getScCdEx());           // サービスセンタCD(-?対応)
                resData.setScNm(result[i].getScNm());               // サービスセンタ名称
                resData.setBillId(result[i].getBillId());           // ビルID
                resData.setBillIdEx(result[i].getBillIdEx());       // ビルID(-?対応)
                resData.setBillNm(result[i].getBillNm());           // ビル名称
                resData.setExtTel(result[i].getExtTel());           // 打ち合わせ電話番号(内線番号)
                resData.setRenrakuTel1(result[i].getRenrakuTel1()); // 電力室電話番号(自ビル収容)
                // CWK2-0019 MA 修正開始
//                resData.setRenrakuTel2(result[i].getRenrakuTel1()); // 電力室電話番号番号(他ビル収容)
                resData.setRenrakuTel2(result[i].getRenrakuTel2()); // 電力室電話番号番号(他ビル収容)
                // CWK2-0019 MA 修正終了

                aryResData[i] = resData;
            }
            res.setContactListResDataBO(aryResData);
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
 * $Log: ContactListBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */