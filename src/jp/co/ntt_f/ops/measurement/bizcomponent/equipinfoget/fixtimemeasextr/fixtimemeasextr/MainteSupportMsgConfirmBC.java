package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiResponseMessage;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.bizcomponent.rmi.AbstractRmiCheckBusinessComponent;
import jp.co.ntt_f.ops.common.constants.YokyuPosFlgConstants;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ReqChgBaseInfo;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ReqChgEquipChg;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ReqDeleteScdul;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ReqEntryScdul;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ReqStopScdul;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 保守支援電文確認処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
final class MainteSupportMsgConfirmBC extends AbstractRmiCheckBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MainteSupportMsgConfirmBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "保守支援電文確認処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
      = MessageHandlerUtil.getMessageHandlingHelper(MainteSupportMsgConfirmBC.class);

    /**
     * 日時のフォーマットです。
     */
    private final SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");

    /**
     * 入力電文不正の場合に出力する異常ログのメッセージＩＤです。
     */
    public static final String MESSAGE_ERROR = "LZ00105";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MainteSupportMsgConfirmBC(BusinessComponentContext context) {

        super(context);
    }


    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 入力電文内容チェックを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // RMI要求電文の取得
        AbstractRmiRequestMessage message = (AbstractRmiRequestMessage) context
                        .get(IRmiMessage.REQUEST_MESSAGE_KEY);

        try {
            String[] msgvalues = new String[2];

            if (message instanceof ReqEntryScdul) {
                // 定時計測採取スケジュール登録要求電文の場合
                ReqEntryScdul req = (ReqEntryScdul) message;

                msgvalues[0] = "ReqEntryScdul";
                // ユーザＩＤ
                String userId = req.getUserId();

                // ユーザ名称チェック
                String userName = req.getUserName();
                userNameCheck(userId, userName, msgvalues);

                // ビルＩＤチェック
                String billId = req.getBillId();
                billIdCheck(userId, billId, msgvalues);

                // スケジュール開始日時チェック
                String scheStrtMdt = req.getScheStrtMdt();
                scheStrtMdtCheck(userId, scheStrtMdt, msgvalues);

                // スケジュール終了日時チェック
                String scheEndMdt = req.getScheEndMdt();
                scheEndMdtCheck(userId, scheEndMdt, msgvalues);

                // スケジュール実行間隔チェック
                String scheExe = req.getScheExe();
                scheExeCheck(userId, scheExe, msgvalues);

                // 要求設備数チェック
                String reqEquipNum = req.getReqEquipNum();
                reqEquipNumCheck(userId, reqEquipNum, msgvalues);

                // 監視装置ＩＤチェック
                String[] sotiId = req.getSotiId();
                sotiIdCheck(userId, sotiId, msgvalues);

            } else if (message instanceof ReqChgBaseInfo) {
                // 定時計測採取基本情報変更要求電文の場合
                ReqChgBaseInfo req = (ReqChgBaseInfo) message;

                msgvalues[0] = "ReqChgBaseInfo";
                // ユーザＩＤ
                String userId = req.getUserId();

                // ユーザ名称チェック
                String userName = req.getUserName();
                userNameCheck(userId, userName, msgvalues);

                // 定時計測スケジュールＩＤチェック
                String teijiScheId = req.getTeijiScheId();
                teijiScheIdCheck(userId, teijiScheId, msgvalues);

                // スケジュール開始日時チェック
                String scheStrtMdt = req.getScheStrtMdt();
                scheStrtMdtCheck(userId, scheStrtMdt, msgvalues);

                // スケジュール終了日時チェック
                String scheEndMdt = req.getScheEndMdt();
                scheEndMdtCheck(userId, scheEndMdt, msgvalues);

                // スケジュール実行間隔チェック
                String scheExe = req.getScheExe();
                scheExeCheck(userId, scheExe, msgvalues);


            } else if (message instanceof ReqChgEquipChg) {
                // 定時計測採取設備変更要求電文の場合
                ReqChgEquipChg req = (ReqChgEquipChg) message;

                msgvalues[0] = "ReqChgEquipChg";
                // ユーザＩＤ
                String userId = req.getUserId();

                // ユーザ名称チェック
                String userName = req.getUserName();
                userNameCheck(userId, userName, msgvalues);

                // 定時計測スケジュールＩＤチェック
                String teijiScheId = req.getTeijiScheId();
                teijiScheIdCheck(userId, teijiScheId, msgvalues);

                // 要求設備数チェック
                String reqEquipNum = req.getReqEquipNum();
                reqEquipNumCheck(userId, reqEquipNum, msgvalues);

                // 要求状態フラグチェック
                String[] yokyuPosFlg = req.getYokyuPosFlg();
                yokyuPosFlgCheck(userId, yokyuPosFlg, msgvalues);

                // 監視装置ＩＤチェック
                String[] sotiId = req.getSotiId();
                sotiIdCheck(userId, sotiId, msgvalues);

            } else if (message instanceof ReqStopScdul) {
                // 定時計測採取スケジュール停止要求電文の場合
                ReqStopScdul req = (ReqStopScdul) message;

                msgvalues[0] = "ReqStopScdul";
                // ユーザＩＤ
                String userId = req.getUserId();

                // ユーザ名称チェック
                String userName = req.getUserName();
                userNameCheck(userId, userName, msgvalues);

                // 定時計測スケジュールＩＤチェック
                String teijiScheId = req.getTeijiScheId();
                teijiScheIdCheck(userId, teijiScheId, msgvalues);

            } else if (message instanceof ReqDeleteScdul) {
                // 定時計測採取スケジュール削除要求電文の場合
                ReqDeleteScdul req = (ReqDeleteScdul) message;

                msgvalues[0] = "ReqDeleteScdul";
                // ユーザＩＤ
                String userId = req.getUserId();

                // ユーザ名称チェック
                String userName = req.getUserName();
                userNameCheck(userId, userName, msgvalues);

                // 定時計測スケジュールＩＤチェック
                String teijiScheId = req.getTeijiScheId();
                teijiScheIdCheck(userId, teijiScheId, msgvalues);

            } else {

                String[] msgvalue = new String[1];
                msgvalue[0] = MESSAGE_ERROR;
                String userId = message.getUserId();
                writeErrorLogParam(FUNCTION_NAME, userId, msgvalue);
                throw new EscapeBusinessComponentException();
            }
        } catch (EscapeBusinessComponentException e) {
            // 応答電文がシステム異常発生を示すよう編集する
            AbstractRmiResponseMessage resMsg = (AbstractRmiResponseMessage)
                                                 context.get(IRmiMessage.RESPONSE_MESSAGE_KEY);
            resMsg.editAsFatalErrorMessage();

            throw e;
        }
    }

    /**
     * <p>[概 要] ユーザ名称の入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェックを行います。</p>
     * <p>[備 考] 桁数チェックは共通チェッククラスでチェック済みとします。</p>
     * @param userId ユーザＩＤ
     * @param userName ユーザ名称
     * @param msgvalues 埋め込み文字列
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void userNameCheck(String userId, String userName, String[] msgvalues)
                    throws EscapeBusinessComponentException {

        if ((StringUtil.toNull(StringUtil.rtrim(userName)) == null)) {

            msgvalues[1] = "userName = " + userName;

            writeErrorLogParam(FUNCTION_NAME, userId, msgvalues);
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] ビルＩＤの入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェック、②桁数チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param billId ビルＩＤ
     * @param msgvalues 埋め込み文字列
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void billIdCheck(String userId, String billId, String[] msgvalues)
                    throws EscapeBusinessComponentException {

        if ((StringUtil.toNull(StringUtil.rtrim(billId)) == null)
                        || ((billId.getBytes()).length != 32)) {

            msgvalues[1] = "billId = " + billId;

            writeErrorLogParam(FUNCTION_NAME, userId, msgvalues);
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] スケジュール開始日時の入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェック、②日付チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param scheStrtMdt スケジュール開始日時
     * @param msgvalues 埋め込み文字列
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void scheStrtMdtCheck(String userId, String scheStrtMdt, String[] msgvalues)
                    throws EscapeBusinessComponentException {

        boolean errorFlg = false;
        df.setLenient(false);
        try {
            if (scheStrtMdt != null) {
                df.parse(scheStrtMdt);
            } else {
                errorFlg = true;
            }
        } catch (ParseException e) {
            errorFlg = true;
        } finally {
            if (errorFlg) {
                msgvalues[1] = "scheStrtMdt = " + scheStrtMdt;

                writeErrorLogParam(FUNCTION_NAME, userId, msgvalues);
                throw new EscapeBusinessComponentException();
            }
        }
    }

    /**
     * <p>[概 要] スケジュール終了日時の入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェック、②日付チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param scheEndMdt スケジュール終了日時
     * @param msgvalues 埋め込み文字列
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void scheEndMdtCheck(String userId, String scheEndMdt, String[] msgvalues)
                    throws EscapeBusinessComponentException {

        boolean errorFlg = false;
        df.setLenient(false);
        try {
            if (scheEndMdt != null) {
                df.parse(scheEndMdt);
            } else {
                errorFlg = true;
            }
        } catch (ParseException e) {
            errorFlg = true;
        } finally {
            if (errorFlg) {
                msgvalues[1] = "scheEndMdt = " + scheEndMdt;

                writeErrorLogParam(FUNCTION_NAME, userId, msgvalues);
                throw new EscapeBusinessComponentException();
            }
        }
    }

    /**
     * <p>[概 要] スケジュール実行間隔の入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param scheExe スケジュール実行間隔
     * @param msgvalues 埋め込み文字列
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void scheExeCheck(String userId, String scheExe, String[] msgvalues)
                    throws EscapeBusinessComponentException {

        boolean errorFlg = false;
        try {
            if (StringUtil.toNull(StringUtil.rtrim(scheExe)) == null) {
                errorFlg = true;
            }
            Integer.parseInt(scheExe);
        } catch (NumberFormatException e) {
            errorFlg = true;
        } finally {
            if (errorFlg) {
                msgvalues[1] = "scheExe = " + scheExe;

                writeErrorLogParam(FUNCTION_NAME, userId, msgvalues);
                throw new EscapeBusinessComponentException();
            }
        }
    }

    /**
     * <p>[概 要] 要求設備数の入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param reqEquipNum 要求設備数
     * @param msgvalues 埋め込み文字列
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void reqEquipNumCheck(String userId, String reqEquipNum, String[] msgvalues)
                    throws EscapeBusinessComponentException {

        boolean errorFlg = false;
        try {
            if (StringUtil.toNull(StringUtil.rtrim(reqEquipNum)) == null) {
                errorFlg = true;
            }
            Integer.parseInt(reqEquipNum);
        } catch (NumberFormatException e) {
            errorFlg = true;
        } finally {
            if (errorFlg) {
                msgvalues[1] = "reqEquipNum = " + reqEquipNum;

                writeErrorLogParam(FUNCTION_NAME, userId, msgvalues);
                throw new EscapeBusinessComponentException();
            }
        }
    }

    /**
     * <p>[概 要] 監視装置ＩＤの入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェック、②桁数チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param sotiId 監視装置ＩＤ
     * @param msgvalues 埋め込み文字列
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void sotiIdCheck(String userId, String[] sotiId, String[] msgvalues)
                    throws EscapeBusinessComponentException {

        boolean errorFlg = false;
        StringBuffer sb = new StringBuffer();
        if (sotiId == null) {
            errorFlg = true;
            sb.append("sotiId = ");
            sb.append(sotiId);
        } else {
            for (int i = 0; i < sotiId.length; i++) {
                if ((StringUtil.toNull(StringUtil.rtrim(sotiId[i])) == null)
                                || ((sotiId[i].getBytes()).length != 32)) {
                    if (errorFlg) {
                        sb.append(", ");
                    } else {
                        errorFlg = true;
                    }
                    sb.append("sotiId[");
                    sb.append(i);
                    sb.append("] = ");
                    sb.append(sotiId[i]);
                }
            }
        }
        if (errorFlg) {
            msgvalues[1] = sb.toString();
            writeErrorLogParam(FUNCTION_NAME, userId, msgvalues);
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] 定時計測スケジュールＩＤの入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェック、②桁数チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param teijiScheId 定時計測スケジュールＩＤ
     * @param msgvalues 埋め込み文字列
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void teijiScheIdCheck(String userId, String teijiScheId, String[] msgvalues)
                    throws EscapeBusinessComponentException {

        boolean errorFlg = false;
        try {
            if ((StringUtil.toNull(StringUtil.rtrim(teijiScheId)) == null)
                            || ((teijiScheId.getBytes()).length != 16)) {
                errorFlg = true;
            }
            Long.parseLong(teijiScheId);
        } catch (NumberFormatException e) {
            errorFlg = true;
        } finally {
            if (errorFlg) {
                msgvalues[1] = "teijiScheId = " + teijiScheId;

                writeErrorLogParam(FUNCTION_NAME, userId, msgvalues);
                throw new EscapeBusinessComponentException();
            }
        }
    }

    /**
     * <p>[概 要] 要求状態フラグの入力チェックを行います。</p>
     * <p>[詳 細] ①必須チェック、②範囲チェック を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param yokyuPosFlg 要求状態フラグ
     * @param msgvalues 埋め込み文字列
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void yokyuPosFlgCheck(String userId, String[] yokyuPosFlg, String[] msgvalues)
                    throws EscapeBusinessComponentException {

        boolean errorFlg = false;
        StringBuffer sb = new StringBuffer();
        try {
            if (yokyuPosFlg == null) {
                errorFlg = true;
                sb.append("yokyuPosFlg = ");
                sb.append(yokyuPosFlg);
            } else {
                for (int i = 0; i < yokyuPosFlg.length; i++) {
                    try {
                        if ((StringUtil.toNull(StringUtil.rtrim(yokyuPosFlg[i])) == null)
                                        || ((Integer.parseInt(yokyuPosFlg[i]) != YokyuPosFlgConstants.ADD) && (Integer
                                                        .parseInt(yokyuPosFlg[i]) != YokyuPosFlgConstants.DELETE))) {
                            if (errorFlg) {
                                sb.append(", ");
                            } else {
                                errorFlg = true;
                            }
                            sb.append("yokyuPosFlg[");
                            sb.append(i);
                            sb.append("] = ");
                            sb.append(yokyuPosFlg[i]);
                        }
                    } catch (NumberFormatException e) {
                        if (errorFlg) {
                            sb.append(", ");
                        } else {
                            errorFlg = true;
                        }
                        sb.append("yokyuPosFlg[");
                        sb.append(i);
                        sb.append("] = ");
                        sb.append(yokyuPosFlg[i]);
                    }
                }
            }
        } finally {
            if (errorFlg) {
                msgvalues[1] = sb.toString();
                writeErrorLogParam(FUNCTION_NAME, userId, msgvalues);
                throw new EscapeBusinessComponentException();
            }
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
 * $Log: MainteSupportMsgConfirmBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
