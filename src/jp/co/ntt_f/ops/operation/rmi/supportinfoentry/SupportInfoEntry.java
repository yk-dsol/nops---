package jp.co.ntt_f.ops.operation.rmi.supportinfoentry;

import java.rmi.RemoteException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SComRelatedFileInfoBO;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportStatusChgAndDelBO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.common.SComSupportBasicEntryBT;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.common.SComSupportHistoryEntryBT;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.common.SComSupportStatusChgAndDelBT;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応情報管理のリモートオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/13 CWK2-0158PT2,CWK2-0159PT2 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福 初版
 * @author 2006/06/13 内海 淳 CWK2-0158PT2,CWK2-0159PT2 対応
 */
public class SupportInfoEntry
        implements ISupportInfoEntry {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoEntry.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(SupportInfoEntry.class);

    /**
     * 実行機能名。
     */
    private static final String FUNCTION_NAME = "対応情報管理のリモートオブジェクト";

    /**
     * エラー内容(必須項目不足) です。
     */
    public static final String ERROR_NAIYO_INDISPENSABLE = "1";

    /**
     * エラー内容(システム異常) です。
     */
    public static final String ERROR_NAIYO_SYSTEMERROR = "8";

    /**
     * エラー内容(該当データ無し) です。
     */
    public static final String ERROR_NAIYO_DATA_NONE = "9";

    /**
     * エラー内容(正常) です。
     */
    public static final String ERROR_NORMAL = "0";

    /**
     * エラー内容(異常) です。
     */
    public static final String ERROR = "1";

    /**
     * DBでNullを設定。
     */
    public static final int int_NULL = -1;

    /**
     * DBでNullを設定。
     */
    public static final long long_NULL = -1;

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SupportInfoEntry";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws RemoteException 通信関連の例外の場合
     */
    public SupportInfoEntry() throws RemoteException {
    }

    /**
     * <p>[概 要] リモートメソッドです。</p>
     * <p>[詳 細] 対応基本テーブルで登録と変更する。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReq リモートでやり取りするオブジェクト
     * @return レスポンスBO
     * @throws RemoteException 通信関連の例外の場合
     */
    public ResSupportInfoEntryChg supportInfoEntryChg(ReqSupportInfoEntryChg newReq) throws RemoteException {

        if (MHH.isDebug()) {
            MHH.debug("############################");
            MHH.debug("Start " + this.getClass().getName()
                    + " supportInfoEntryChg");
            MHH.debug("supportInfoEntryChg : " + newReq.toString());
            MHH.debug("############################");
        }
        // コンポーネントコンテキストにセット
        BusinessComponentContext context = new BusinessComponentContext();
        // 対応基本TBL登録･更新,対応履歴登録・更新用BO
        SComSupportBasicEntryBO reqBo = new SComSupportBasicEntryBO();

        ResSupportInfoEntryChg result = new ResSupportInfoEntryChg();

        // 開始ログを出力する
        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME);

        try {
            boolean flg = chk(newReq);
            if (!flg) {
                result.setErrorNaiyo(ERROR_NAIYO_INDISPENSABLE);
                result.setStat(ERROR);
                return result;
            }

            reqBo.setSenderIpAddress(newReq.getIpAddress());
            reqBo.setPersonalUserId(newReq.getUserId());

            if (newReq.getOpcSbtCd() != null) {
                reqBo.setOpcSbtCd(Integer.parseInt(newReq.getOpcSbtCd()));
            } else {
                reqBo.setOpcSbtCd(NullValueConstants.INT_NULL);
            }
            reqBo.setPersonalUserName(newReq.getUserName());
            reqBo.setCompanyNm(newReq.getCompanyNm());
            reqBo.setBusyoNm(newReq.getBusyoNm());

            reqBo.setUserId(newReq.getUserId());

            if (newReq.getUserKbn() != null) {
                reqBo.setUserKbn(Integer.parseInt(newReq.getUserKbn()));
                reqBo.setHaUserKbnCd(Integer.parseInt(newReq.getUserKbn()));
            } else {
                if (MHH.isDebug()) {
                    MHH.debug(" ログインユーザ（ユーザ区分）は必須項目です。");
                }
                result.setErrorNaiyo(ERROR_NAIYO_INDISPENSABLE);
                result.setStat(ERROR);
                return result;
            }
            if (newReq.getHaSitenCd() != null) {
                reqBo.setHaSitenCd(Integer.parseInt(newReq.getHaSitenCd()));
            } else {
                reqBo.setHaSitenCd(NullValueConstants.INT_NULL);
            }
            if (newReq.getReqSbtCd() != null) {
                reqBo.setReqSbtCd(Integer.parseInt(newReq.getReqSbtCd()));
            } else {
                if (MHH.isDebug()) {
                    MHH.debug(" 対応情報要求種別ＣＤは必須項目です。");
                }
                result.setErrorNaiyo(ERROR_NAIYO_INDISPENSABLE);
                result.setStat(ERROR);
                return result;
            }
            if (newReq.getTaiouId() != null) {
                reqBo.setTaiouId(Long.parseLong(newReq.getTaiouId()));
            } else {
                reqBo.setTaiouId(NullValueConstants.LONG_NULL);
            }
            if (newReq.getJohoKbnCd() != null) {
                reqBo.setJohokbnCd(Integer.parseInt(newReq.getJohoKbnCd()));
            } else {
                if (MHH.isDebug()) {
                    MHH.debug(" 情報区分ＣＤは必須項目です。");
                }
                result.setErrorNaiyo(ERROR_NAIYO_INDISPENSABLE);
                result.setStat(ERROR);
               return result;
            }
            if (newReq.getJohoSbtCd() != null) {
                reqBo.setJohosbtCd(Integer.parseInt(newReq.getJohoSbtCd()));
            } else {
                if (MHH.isDebug()) {
                    MHH.debug(" 情報種別ＣＤは必須項目です。");
                }
                result.setErrorNaiyo(ERROR_NAIYO_INDISPENSABLE);
                result.setStat(ERROR);
                return result;
            }
            if (newReq.getTaiouYusenCd() != null) {
                reqBo.setTaiouYusenCd(Integer.parseInt(newReq.getTaiouYusenCd()));
            } else {
                if (MHH.isDebug()) {
                    MHH.debug(" 対応優先ＣＤは必須項目です。");
                }
                result.setErrorNaiyo(ERROR_NAIYO_INDISPENSABLE);
                result.setStat(ERROR);
                return result;
            }
            if (newReq.getSitenCd() != null) {
                reqBo.setSitenCd(Integer.parseInt(newReq.getSitenCd()));
            } else {
                reqBo.setSitenCd(NullValueConstants.INT_NULL);
            }
            if (newReq.getEigyoCd() != null) {
                reqBo.setEigyoCd(Integer.parseInt(newReq.getEigyoCd()));
            } else {
                reqBo.setEigyoCd(NullValueConstants.INT_NULL);
            }

            if (newReq.getScCd() == null) {
                reqBo.setScCd(NullValueConstants.INT_NULL);
            } else if (newReq.getScCd().length() == 0) {
                reqBo.setScCd(int_NULL);
            } else {
                reqBo.setScCd(Integer.parseInt(newReq.getScCd()));
            }

            reqBo.setBillId(newReq.getBillId());
            reqBo.setBillNm(newReq.getBillNm());

            if (newReq.getFloorCd() == null) {
                reqBo.setFloorCd(NullValueConstants.INT_NULL);
            } else if (newReq.getFloorCd().length() == 0) {
                reqBo.setFloorCd(int_NULL);
            } else {
                reqBo.setFloorCd(Integer.parseInt(newReq.getFloorCd()));
            }

            reqBo.setFloorNm(newReq.getFloorNm());
            reqBo.setSotiId(newReq.getSotiId());
            reqBo.setTaiouSotNm(newReq.getTaiouSotNm());
            reqBo.setSotNm2(newReq.getSotNm2());

            if (newReq.getGoki() == null) {
                reqBo.setGoki(NullValueConstants.INT_NULL);
            } else if (newReq.getGoki().length() == 0) {
                reqBo.setGoki(int_NULL);
            } else {
                reqBo.setGoki(Integer.parseInt(newReq.getGoki()));
            }

            if (newReq.getKeihoId() == null) {
                reqBo.setKeihoId(NullValueConstants.LONG_NULL);
            } else if (newReq.getKeihoId().length() == 0) {
                reqBo.setKeihoId(long_NULL);
            } else {
                reqBo.setKeihoId(Long.parseLong(newReq.getKeihoId()));
            }

            if (newReq.getKeihouSbtCd() == null) {
                reqBo.setKeihousbtCd(NullValueConstants.INT_NULL);
            } else if (newReq.getKeihouSbtCd().length() == 0) {
                reqBo.setKeihousbtCd(int_NULL);
            } else {
                reqBo.setKeihousbtCd(Integer.parseInt(newReq.getKeihouSbtCd()));
            }

            if (newReq.getKeihouCd() == null) {
                reqBo.setKeihouCd(NullValueConstants.INT_NULL);
            } else if (newReq.getKeihouCd().length() == 0) {
                reqBo.setKeihouCd(int_NULL);
            } else {
                reqBo.setKeihouCd(Integer.parseInt(newReq.getKeihouCd()));
            }

            reqBo.setKeihouNm(newReq.getKeihouNm());

            if (newReq.getTaiouBunruiCd() == null) {
                reqBo.setTaioubunruiCd(NullValueConstants.INT_NULL);
            } else if (newReq.getTaiouBunruiCd().length() == 0) {
                reqBo.setTaioubunruiCd(int_NULL);
            } else {
                reqBo.setTaioubunruiCd(Integer.parseInt(newReq.getTaiouBunruiCd()));
            }

            if (newReq.getSisnJgshCd() == null) {
                reqBo.setSisnjgshCd(NullValueConstants.INT_NULL);
            } else if (newReq.getSisnJgshCd().length() == 0) {
                reqBo.setSisnjgshCd(int_NULL);
            } else {
                reqBo.setSisnjgshCd(Integer.parseInt(newReq.getSisnJgshCd()));
            }

            reqBo.setSisnjgshNm(newReq.getSisnJgshNm());

            if (newReq.getSisnKaiCd() == null) {
                reqBo.setSisnkaiSoCd(NullValueConstants.INT_NULL);
            } else if (newReq.getSisnKaiCd().length() == 0) {
                reqBo.setSisnkaiSoCd(int_NULL);
            } else {
                reqBo.setSisnkaiSoCd(Integer.parseInt(newReq.getSisnKaiCd()));
            }

            reqBo.setSisnkaiTaNm(newReq.getSisnKaiNm());

            // 日付情報変換設定("YYYYMMDDHHMI")
            SimpleDateFormat sdf = new SimpleDateFormat();
            sdf.setLenient(true);
            // 日付の出力形式を設定
            sdf.applyPattern("yyyyMMddHHmm");
            if (newReq.getHatuDt() != null) {
                try {
                    // 指定したフォーマットで生成した日付情報を設定する
                    reqBo.setHatuDt(new Timestamp(sdf.parse(newReq.getHatuDt()).getTime()));
                } catch (ParseException e) {
                    throw new BusinessComponentException(e.getMessage());
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug(" 発生日時は必須項目です。");
                }
                result.setErrorNaiyo(ERROR_NAIYO_INDISPENSABLE);
                result.setStat(ERROR);
                return result;
            }
            if (newReq.getHukuDt() != null) {
                try {
                    // 指定したフォーマットで生成した日付情報を設定する
                    reqBo.setHukuDt(new Timestamp(sdf.parse(newReq.getHukuDt()).getTime()));
                } catch (ParseException e) {
                    throw new BusinessComponentException(e.getMessage());
                }
            }

            if (newReq.getScHikitugiFlg() == null) {
                reqBo.setScHikitugiFlg(NullValueConstants.INT_NULL);
            } else if (newReq.getScHikitugiFlg().length() == 0) {
                reqBo.setScHikitugiFlg(int_NULL);
            } else {
                reqBo.setScHikitugiFlg(Integer.parseInt(newReq.getScHikitugiFlg()));
            }

            reqBo.setSyukeiKbn(newReq.getSyukeiKbn());
            reqBo.setKiji400(newReq.getKiji());

            if (newReq.getMakerKoukaiInfoNum() == null) {
                reqBo.setMakerNum(NullValueConstants.LONG_NULL);
            } else if (newReq.getMakerKoukaiInfoNum().length() == 0) {
                reqBo.setMakerNum(long_NULL);
            } else {
                reqBo.setMakerNum(Long.parseLong(newReq.getMakerKoukaiInfoNum()));
            }

            reqBo.setMakerKbnFlg(chArrayInt(newReq.getAddDeleteMakerFlg()));
            reqBo.setMakerCd(chArrayInt(newReq.getMakerCd()));
            reqBo.setMakerNm(newReq.getMakerNm());

            if (newReq.getFdcInfoNum() == null) {
                reqBo.setFdcInfoNum(NullValueConstants.INT_NULL);
            } else if (newReq.getFdcInfoNum().length() == 0) {
                reqBo.setFdcInfoNum(int_NULL);
            } else {
                reqBo.setFdcInfoNum(Integer.parseInt(newReq.getFdcInfoNum()));
            }

            reqBo.setFdcCd(chArrayInt(newReq.getAddDeleteKosyoFlg()));
            reqBo.setCardNo(newReq.getFdcNo());
            reqBo.setSophiaCardNo(newReq.getSophiaCardNo());
            reqBo.setFdcId(chArrayLong(newReq.getFdcId()));

            reqBo.setTaiouHakkouKnm(newReq.getTaiouHakkouKnm());
            reqBo.setTaiouHakkouBnm(newReq.getTaiouHakkouBmn());
            reqBo.setTaiouHakkouNm(newReq.getTaiouHakkouNm());
            reqBo.setTaiouEndKnm(newReq.getTaiouEndKnm());
            reqBo.setTaiouEndBnm(newReq.getTaiouEndBnm());
            reqBo.setTaiouEndNm(newReq.getTaiouEndNm());

            if (newReq.getTidenGeinCd() == null) {
                reqBo.setTidenGain(NullValueConstants.INT_NULL);
            } else if (newReq.getTidenGeinCd().length() == 0) {
                reqBo.setTidenGain(int_NULL);
            } else {
                reqBo.setTidenGain(Integer.parseInt(newReq.getTidenGeinCd()));
            }

            reqBo.setHeHuFlg(1); // 発生警報のみ（固定）

            // チェックパターンは警報画面からの遷移時のチェックと同じ
            reqBo.setCallOrigin(SComSupportBasicEntryBO.CALL_ORIGIN_EVENT);

            // ビジネスオブジェクトの格納
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBo);
            SComSupportBasicEntryBT entry = new SComSupportBasicEntryBT(context);

            entry.action();

            SComSupportBasicEntryBO resBo = (SComSupportBasicEntryBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            if (resBo.getProcessResult() == ProcessResultConstants.NORMAL) {
                result.setStat(ERROR_NORMAL);
            } else {
                result.setStat(ERROR);
            }
            result.setErrorNaiyo(ERROR_NORMAL);
            if (resBo.getErrorNaiyo() != NullValueConstants.INT_NULL) {
                result.setErrorNaiyo(String.valueOf(resBo.getErrorNaiyo()));
                if (ERROR_NAIYO_DATA_NONE.equals(result.getErrorNaiyo())) {
                    result.setStat(ERROR_NORMAL);
                }
            }
            if (NullValueConstants.LONG_NULL != resBo.getTaiouId()) {
                result.setTaiouId(String.valueOf(resBo.getTaiouId()));
            }
            if (NullValueConstants.LONG_NULL != resBo.getTaiouRId()) {
                result.setTaiouRid(String.valueOf(resBo.getTaiouRId()));
            }

        } catch (EscapeBusinessComponentException e) {

            SComSupportBasicEntryBO resBo = (SComSupportBasicEntryBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            if (resBo != null && resBo.getProcessResult() == ProcessResultConstants.NORMAL) {
                result.setStat(ERROR_NORMAL);
            } else {
                result.setStat(ERROR);
            }
            if (resBo != null && resBo.getErrorNaiyo() != NullValueConstants.INT_NULL) {
                result.setErrorNaiyo(String.valueOf(resBo.getErrorNaiyo()));
                if (ERROR_NAIYO_DATA_NONE.equals(result.getErrorNaiyo())) {
                    result.setStat(ERROR_NORMAL);
                }
            } else {
                result.setErrorNaiyo(ERROR_NAIYO_SYSTEMERROR);
            }
            if (resBo != null && NullValueConstants.LONG_NULL != resBo.getTaiouRId()) {
                result.setTaiouRid(String.valueOf(resBo.getTaiouRId()));
            }
            if (resBo != null && NullValueConstants.LONG_NULL != resBo.getTaiouRId()) {
                result.setTaiouRid(String.valueOf(resBo.getTaiouRId()));
            }

            //CWK2-0158PT2,CWK2-0159PT2 追加開始
            // 呼出し側のエラー電文にいる項目..
            if (MHH.isDebug()) {
                MHH.debug("############################");
                MHH.debug("supportInfoEntryChg : " + newReq.toString());
                MHH.debug("### RMI戻り値 ###");
                MHH.debug("ステータス " + result.getStat());
                MHH.debug("エラー内容 " + result.getErrorNaiyo());
                MHH.debug("対応基本ID " + result.getTaiouId());
                MHH.debug("対応履歴ID " + result.getTaiouRid());
                MHH.debug("############################");
            }
            //CWK2-0158PT2,CWK2-0159PT2 追加終了
            return result;
        } catch (BusinessComponentException e) {

            SComSupportBasicEntryBO resBo = (SComSupportBasicEntryBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            if (resBo != null && resBo.getProcessResult() == ProcessResultConstants.NORMAL) {
                result.setStat(ERROR_NORMAL);
            } else {
                result.setStat(ERROR);
            }
            if (resBo != null && resBo.getErrorNaiyo() != NullValueConstants.INT_NULL) {
                result.setErrorNaiyo(String.valueOf(resBo.getErrorNaiyo()));
                if (ERROR_NAIYO_DATA_NONE.equals(result.getErrorNaiyo())) {
                    result.setStat(ERROR_NORMAL);
                }
            } else {
                result.setErrorNaiyo(ERROR_NAIYO_SYSTEMERROR);
            }
            if (resBo != null && NullValueConstants.LONG_NULL != resBo.getTaiouRId()) {
                result.setTaiouRid(String.valueOf(resBo.getTaiouRId()));
            }
            if (resBo != null && NullValueConstants.LONG_NULL != resBo.getTaiouRId()) {
                result.setTaiouRid(String.valueOf(resBo.getTaiouRId()));
            }
            // エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(FUNCTION_NAME,
                    newReq.getUserId(),
                    e);
            logHelper.writeLog();
            // 呼出し側のエラー電文にいる項目..
            if (MHH.isDebug()) {
                MHH.debug("############################");
                MHH.debug("supportInfoEntryChg : " + newReq.toString());
                MHH.debug("### RMI戻り値 ###");
                MHH.debug("ステータス " + result.getStat());
                MHH.debug("エラー内容 " + result.getErrorNaiyo());
                MHH.debug("対応基本ID " + result.getTaiouId());
                MHH.debug("対応履歴ID " + result.getTaiouRid());
                MHH.debug("############################");
            }
            return result;
        } catch (Exception e) {

            result.setStat(ERROR);
            result.setErrorNaiyo(ERROR_NAIYO_SYSTEMERROR);
            // エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(FUNCTION_NAME,
                    newReq.getUserId(),
                    new BusinessComponentException(e.getMessage()));
            logHelper.writeLog();
            // 呼出し側のエラー電文にいる項目
            if (MHH.isDebug()) {
                MHH.debug("############################");
                MHH.debug("supportInfoEntryChg : " + newReq.toString());
                MHH.debug("### RMI戻り値 ###");
                MHH.debug("ステータス " + result.getStat());
                MHH.debug("エラー内容 " + result.getErrorNaiyo());
                MHH.debug("対応基本ID " + result.getTaiouId());
                MHH.debug("対応履歴ID " + result.getTaiouRid());
                MHH.debug("############################");
            }
            return result;
        }

        if (MHH.isDebug()) {
            MHH.debug("### RMI戻り値 ###");
            MHH.debug("ステータス " + result.getStat());
            MHH.debug("エラー内容 " + result.getErrorNaiyo());
            MHH.debug("対応基本ID " + result.getTaiouId());
            MHH.debug("対応履歴ID " + result.getTaiouRid());
        }

        // 終了ログを出力する
        writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME);
        if (MHH.isDebug()) {
            MHH.debug("############################");
            MHH.debug("End " + this.getClass().getName()
                    + " supportInfoEntryChg");
            MHH.debug("############################");
        }
        return result;
    }

    /**
     * <p>[概 要] リモートメソッドです。</p>
     * <p>[詳 細] 対応履歴テーブルで登録と変更する。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReq リモートでやり取りするオブジェクト
     * @return レスポンスBO
     * @throws RemoteException 通信関連の例外の場合
     */
    public ResSupportHistoryEntryChg supportHistoryEntryChg(ReqSupportHistoryEntryChg newReq) throws RemoteException {

        if (MHH.isDebug()) {
            MHH.debug("############################");
            MHH.debug("Start " + this.getClass().getName()
                    + " supportHistoryEntryChg");
            MHH.debug("supportHistoryEntryChg : " + newReq.toString());
            MHH.debug("############################");
        }
        // コンポーネントコンテキストにセット
        BusinessComponentContext context = new BusinessComponentContext();
        // 対応基本TBL登録･更新,対応履歴登録・更新用BO
        SComSupportBasicEntryBO reqBo = new SComSupportBasicEntryBO();

        ResSupportHistoryEntryChg result = new ResSupportHistoryEntryChg();

        // 開始ログを出力する
        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME);

        try {
            boolean flg = chk(newReq);
            if (!flg) {
                result.setErrorNaiyo(ERROR_NAIYO_INDISPENSABLE);
                result.setStat(ERROR);
                return result;
            }
            reqBo.setSenderIpAddress(newReq.getIpAddress());
            reqBo.setPersonalUserId(newReq.getUserId());
            reqBo.setOpcSbtCd(Integer.parseInt(newReq.getOpcSbtCd()));
            reqBo.setPersonalUserName(newReq.getUserName());
            reqBo.setCompanyNm(newReq.getCompanyNm());
            reqBo.setBusyoNm(newReq.getBusyoNm());

            reqBo.setUserId(newReq.getUserId());

            if (newReq.getUpdateUserKbn() != null) {
                reqBo.setUserKbn(Integer.parseInt(newReq.getUpdateUserKbn()));
                reqBo.setHaUserKbnCd(Integer.parseInt(newReq.getUpdateUserKbn()));
            } else {
                if (MHH.isDebug()) {
                    MHH.debug(" ログインユーザ（ユーザ区分）は必須項目です。");
                }
                result.setErrorNaiyo(ERROR_NAIYO_INDISPENSABLE);
                result.setStat(ERROR);
                return result;
            }
            if (newReq.getUpdateUserSitenCd() != null) {
                reqBo.setHaSitenCd(Integer.parseInt(newReq.getUpdateUserSitenCd()));
            } else {
                reqBo.setHaSitenCd(NullValueConstants.INT_NULL);
            }
            if (newReq.getReqSbtCd() != null) {
                reqBo.setReqSbtCd(Integer.parseInt(newReq.getReqSbtCd()));
            } else {
                if (MHH.isDebug()) {
                    MHH.debug(" 対応情報要求種別ＣＤは必須項目です。");
                }
                result.setErrorNaiyo(ERROR_NAIYO_INDISPENSABLE);
                result.setStat(ERROR);
                return result;
            }
            if (newReq.getTaiouId() != null) {
                reqBo.setTaiouId(Long.parseLong(newReq.getTaiouId()));
            } else {
                if (MHH.isDebug()) {
                    MHH.debug(" 対応基本ＩＤは必須項目です。");
                }
                result.setErrorNaiyo(ERROR_NAIYO_INDISPENSABLE);
                result.setStat(ERROR);
                return result;
            }
            if (newReq.getTaiouRid() != null) {
                reqBo.setTaiouRId(Long.parseLong(newReq.getTaiouRid()));
            } else {
                reqBo.setTaiouRId(NullValueConstants.LONG_NULL);
            }
            if (newReq.getTaiouKbnCd() != null) {
                reqBo.setTaiouKbn(Integer.parseInt(newReq.getTaiouKbnCd()));
            } else {
                if (MHH.isDebug()) {
                    MHH.debug(" 対応区分ＣＤは必須項目です。");
                }
                result.setErrorNaiyo(ERROR_NAIYO_INDISPENSABLE);
                result.setStat(ERROR);
                return result;
            }

            if (newReq.getSitenCd() == null) {
                reqBo.setSitenCd(NullValueConstants.INT_NULL);
            } else if (newReq.getSitenCd().length() == 0) {
                reqBo.setSitenCd(int_NULL);
            } else {
                reqBo.setSitenCd(Integer.parseInt(newReq.getSitenCd()));
            }
            if (newReq.getEigyoCd() == null) {
                reqBo.setEigyoCd(NullValueConstants.INT_NULL);
            } else if (newReq.getEigyoCd().length() == 0) {
                reqBo.setEigyoCd(int_NULL);
            } else {
                reqBo.setEigyoCd(Integer.parseInt(newReq.getEigyoCd()));
            }
            if (newReq.getScCd() == null) {
                reqBo.setScCd(NullValueConstants.INT_NULL);
            } else if (newReq.getScCd().length() == 0) {
                reqBo.setScCd(int_NULL);
            } else {
                reqBo.setScCd(Integer.parseInt(newReq.getScCd()));
            }

            reqBo.setBillId(newReq.getBillId());
            reqBo.setBillNm(newReq.getBillNm());

            if (newReq.getFloorCd() == null) {
                reqBo.setFloorCd(NullValueConstants.INT_NULL);
            } else if (newReq.getFloorCd().length() == 0) {
                reqBo.setFloorCd(int_NULL);
            } else {
                reqBo.setFloorCd(Integer.parseInt(newReq.getFloorCd()));
            }

            reqBo.setFloorNm(newReq.getFloorNm());
            reqBo.setSotiId(newReq.getSotiId());

            reqBo.setTaiouSotNm(newReq.getTaiouSotNm());
            reqBo.setSotNm2(newReq.getSotNm2());

            if (newReq.getGoki() == null) {
                reqBo.setGoki(NullValueConstants.INT_NULL);
            } else if (newReq.getGoki().length() == 0) {
                reqBo.setGoki(int_NULL);
            } else {
                reqBo.setGoki(Integer.parseInt(newReq.getGoki()));
            }
            if (newReq.getKeihoId() == null) {
                reqBo.setKeihoId(NullValueConstants.LONG_NULL);
            } else if (newReq.getKeihoId().length() == 0) {
                reqBo.setKeihoId(long_NULL);
            } else {
                reqBo.setKeihoId(Long.parseLong(newReq.getKeihoId()));
            }
            if (newReq.getKeihouSbtCd() == null) {
                reqBo.setKeihousbtCd(NullValueConstants.INT_NULL);
            } else if (newReq.getKeihouSbtCd().length() == 0) {
                reqBo.setKeihousbtCd(int_NULL);
            } else {
                reqBo.setKeihousbtCd(Integer.parseInt(newReq.getKeihouSbtCd()));
            }
            if (newReq.getKeihouCd() == null) {
                reqBo.setKeihouCd(NullValueConstants.INT_NULL);
            } else if (newReq.getKeihouCd().length() == 0) {
                reqBo.setKeihouCd(int_NULL);
            } else {
                reqBo.setKeihouCd(Integer.parseInt(newReq.getKeihouCd()));
            }

            reqBo.setKeihouNm(newReq.getKeihouNm());

            if (newReq.getTaiouBunruiCd() == null) {
                reqBo.setTaioubunruiCd(NullValueConstants.INT_NULL);
            } else if (newReq.getTaiouBunruiCd().length() == 0) {
                reqBo.setTaioubunruiCd(int_NULL);
            } else {
                reqBo.setTaioubunruiCd(Integer.parseInt(newReq.getTaiouBunruiCd()));
            }
            if (newReq.getRenHaisnSId() == null) {
                reqBo.setRenHaisnSId(NullValueConstants.LONG_NULL);
            } else if (newReq.getRenHaisnSId().length() == 0) {
                reqBo.setRenHaisnSId(long_NULL);
            } else {
                reqBo.setRenHaisnSId(Long.parseLong(newReq.getRenHaisnSId()));
            }
            if (newReq.getEnkseId() == null) {
                reqBo.setRemoteControlSetId(NullValueConstants.LONG_NULL);
            } else if (newReq.getEnkseId().length() == 0) {
                reqBo.setRemoteControlSetId(long_NULL);
            } else {
                reqBo.setRemoteControlSetId(Long.parseLong(newReq.getEnkseId()));
            }
            if (newReq.getMacsSeigyosId() == null) {
                reqBo.setAirConditioningRemoteControlSetId(NullValueConstants.LONG_NULL);
            } else if (newReq.getMacsSeigyosId().length() == 0) {
                reqBo.setAirConditioningRemoteControlSetId(long_NULL);
            } else {
                reqBo.setAirConditioningRemoteControlSetId(Long.parseLong(newReq.getMacsSeigyosId()));
            }
            if (newReq.getHeHuFlg() == null) {
                reqBo.setHeHuFlg(NullValueConstants.INT_NULL);
            } else if (newReq.getHeHuFlg().length() == 0) {
                reqBo.setHeHuFlg(int_NULL);
            } else {
                reqBo.setHeHuFlg(Integer.parseInt(newReq.getHeHuFlg()));
            }
            if (newReq.getSisnJgshCd() == null) {
                reqBo.setSisnjgshCd(NullValueConstants.INT_NULL);
            } else if (newReq.getSisnJgshCd().length() == 0) {
                reqBo.setSisnjgshCd(int_NULL);
            } else {
                reqBo.setSisnjgshCd(Integer.parseInt(newReq.getSisnJgshCd()));
            }

            reqBo.setSisnjgshNm(newReq.getSisnJgshNm());

            if (newReq.getSisnKaiCd() == null) {
                reqBo.setSisnkaiSoCd(NullValueConstants.INT_NULL);
            } else if (newReq.getSisnKaiCd().length() == 0) {
                reqBo.setSisnkaiSoCd(int_NULL);
            } else {
                reqBo.setSisnkaiSoCd(Integer.parseInt(newReq.getSisnKaiCd()));
            }

            reqBo.setSisnkaiTaNm(newReq.getSisnKaiNm());

            // 日付情報変換設定("YYYYMMDDHHMI")
            SimpleDateFormat sdf = new SimpleDateFormat();
            sdf.setLenient(true);
            // 日付の出力形式を設定
            sdf.applyPattern("yyyyMMddHHmm");
            if (newReq.getHatuDt() != null) {
                try {
                    // 指定したフォーマットで生成した日付情報を設定する
                    reqBo.setTaiouMdt(new Timestamp(sdf.parse(newReq.getHatuDt()).getTime()));
                } catch (ParseException e) {
                    throw new BusinessComponentException(e.getMessage());
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug(" 対応日時は必須項目です。");
                }
                result.setErrorNaiyo(ERROR_NAIYO_INDISPENSABLE);
                result.setStat(ERROR);
                return result;
            }

            reqBo.setJisya(newReq.getTaiouCompNm());
            reqBo.setJiBmn(newReq.getTaiouBumnNm());
            reqBo.setTaiouNm(newReq.getTaiouTantoNm());

            if (newReq.getRenrakuDomFlg() == null) {
                reqBo.setRenrakuDom(NullValueConstants.INT_NULL);
            } else if (newReq.getRenrakuDomFlg().length() == 0) {
                reqBo.setRenrakuDom(int_NULL);
            } else {
                reqBo.setRenrakuDom(Integer.parseInt(newReq.getRenrakuDomFlg()));
            }
            if (newReq.getSoshinCd() == null) {
                reqBo.setRenrakuSCd(NullValueConstants.INT_NULL);
            } else if (newReq.getSoshinCd().length() == 0) {
                reqBo.setRenrakuSCd(int_NULL);
            } else {
                reqBo.setRenrakuSCd(Integer.parseInt(newReq.getSoshinCd()));
            }
            if (newReq.getPublishResultCd() == null) {
                reqBo.setRenrakuKeka(NullValueConstants.INT_NULL);
            } else if (newReq.getPublishResultCd().length() == 0) {
                reqBo.setRenrakuKeka(int_NULL);
            } else {
                reqBo.setRenrakuKeka(Integer.parseInt(newReq.getPublishResultCd()));
            }

            reqBo.setNgYouin(newReq.getNgYouin());
            reqBo.setAudiCompNm(newReq.getTaiouAheadCompNm());
            reqBo.setAudiBumnNm(newReq.getTaiouAheadBumnNm());
            reqBo.setAudiTaioTaNm(newReq.getTaiouAheadTantoNm());
            reqBo.setAudiTel(newReq.getTaiouAheadContactPersonNo());
            reqBo.setTaiouNaiyo(newReq.getTaiouNaiyo());

            // 関連ファイル関連
            if (newReq.getTaiouTenpInfoNum() != null && !"0".equals(newReq.getTaiouTenpInfoNum())) {
                // 関連ファイル情報数
                int iTaiouTenpInfoNum = Integer.parseInt(newReq.getTaiouTenpInfoNum());
                List lstTempFileList = new ArrayList();
                SComRelatedFileInfoBO fileInfoBO = null;

                String[] strAddDeleteFlg = newReq.getAddDeleteFlg();
                // 追加削除フラグ変換処理
                for (int i = 0; i < strAddDeleteFlg.length; i++) {
                    if ("1".equals(strAddDeleteFlg[i])) {
                        // 追加の場合
                        strAddDeleteFlg[i] = SComRelatedFileInfoBO.ADD_FLG;
                    } else if ("0".equals(strAddDeleteFlg[i])) {
                        // 削除の場合
                        strAddDeleteFlg[i] = SComRelatedFileInfoBO.DEL_FLG;
                    }
                }

                String[] strTaiouTenpNm = newReq.getTaiouTenpNm();
                byte[][] strMainBodyOfObject = newReq.getMainBodyOfObject();
                String[] strTaiouTenpRid = newReq.getTaiouTenpRid();

                for (int i = 0; i < iTaiouTenpInfoNum; i++) {
                    fileInfoBO = new SComRelatedFileInfoBO();

                    fileInfoBO.setAddDelFlg(strAddDeleteFlg[i]);
                    if (strAddDeleteFlg[i].equals(SComRelatedFileInfoBO.ADD_FLG)) {
                        // 登録時処理
                        // フルパスからファイル名を取得する
                        String strFullPath = strTaiouTenpNm[i];
                        int iLastIndex = 0;
                        if ((iLastIndex = strFullPath.lastIndexOf("\\")) != -1) {
                            // WindowsPathの場合
                            fileInfoBO.setTempFileNm(strFullPath.substring(iLastIndex + 1, strFullPath.length()));
                        } else if ((iLastIndex = strFullPath.lastIndexOf("/")) != -1) {
                            // UnixPathの場合
                            fileInfoBO.setTempFileNm(strFullPath.substring(iLastIndex + 1, strFullPath.length()));
                        } else {
                            // どちらでもない場合は、ファイル名のみと判断する。
                            fileInfoBO.setTempFileNm(strFullPath);
                        }
                        fileInfoBO.setTempFilePath(strFullPath); // フルパスを設定する。
                        fileInfoBO.setTempFile(strMainBodyOfObject[i]); // 添付ファイルを設定する。
                        fileInfoBO.setTempFileSize(strMainBodyOfObject[i].length); // 添付ファイルサイズを設定する。
                    } else if (strAddDeleteFlg[i].equals(SComRelatedFileInfoBO.DEL_FLG)) {
                        // 削除時処理
                        fileInfoBO.setTaiouTenpRid(Long.parseLong(strTaiouTenpRid[i])); // 関連ファイルIDを設定する。
                    }

                    lstTempFileList.add(fileInfoBO);
                }
                // 関連ファイル情報数設定
                reqBo.setTempFileNum(iTaiouTenpInfoNum);
                // 関連ファイル情報設定
                reqBo.setTempFileList(lstTempFileList);
            } else {
                reqBo.setTempFileNum(NullValueConstants.INT_NULL);
            }

            // チェックパターンは警報画面からの遷移時のチェックと同じ
            reqBo.setCallOrigin(SComSupportBasicEntryBO.CALL_ORIGIN_EVENT);

            // ビジネスオブジェクトの格納
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBo);
            SComSupportHistoryEntryBT entry = new SComSupportHistoryEntryBT(context);

            entry.action();

            SComSupportBasicEntryBO resBo = (SComSupportBasicEntryBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            if (resBo.getProcessResult() == ProcessResultConstants.NORMAL) {
                result.setStat(ERROR_NORMAL);
            } else {
                result.setStat(ERROR);
            }
            result.setErrorNaiyo(ERROR_NORMAL);
            if (resBo.getErrorNaiyo() != NullValueConstants.INT_NULL) {
                result.setErrorNaiyo(String.valueOf(resBo.getErrorNaiyo()));
                if (ERROR_NAIYO_DATA_NONE.equals(result.getErrorNaiyo())) {
                    result.setStat(ERROR_NORMAL);
                }
            }
            if (NullValueConstants.LONG_NULL != resBo.getTaiouRId()) {
                result.setTaiouRid(String.valueOf(resBo.getTaiouRId()));
            }

        } catch (EscapeBusinessComponentException e) {

            SComSupportBasicEntryBO resBo = (SComSupportBasicEntryBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            if (resBo != null && resBo.getProcessResult() == ProcessResultConstants.NORMAL) {
                result.setStat(ERROR_NORMAL);
            } else {
                result.setStat(ERROR);
            }
            if (resBo != null && resBo.getErrorNaiyo() != NullValueConstants.INT_NULL) {
                result.setErrorNaiyo(String.valueOf(resBo.getErrorNaiyo()));
                if (ERROR_NAIYO_DATA_NONE.equals(result.getErrorNaiyo())) {
                    result.setStat(ERROR_NORMAL);
                }
            } else {
                result.setErrorNaiyo(ERROR_NAIYO_SYSTEMERROR);
            }
            if (resBo != null && NullValueConstants.LONG_NULL != resBo.getTaiouRId()) {
                result.setTaiouRid(String.valueOf(resBo.getTaiouRId()));
            }

            //CWK2-0158PT2,CWK2-0159PT2 追加開始
            // 呼出し側のエラー電文にいる項目
            if (MHH.isDebug()) {
                MHH.debug("############################");
                MHH.debug("supportHistoryEntryChg : " + newReq.toString());
                MHH.debug("### RMI戻り値 ###");
                MHH.debug("ステータス " + result.getStat());
                MHH.debug("エラー内容 " + result.getErrorNaiyo());
                MHH.debug("対応履歴ID " + result.getTaiouRid());
                MHH.debug("############################");
            }
            //CWK2-0158PT2,CWK2-0159PT2 追加終了
            return result;
        } catch (BusinessComponentException e) {

            SComSupportBasicEntryBO resBo = (SComSupportBasicEntryBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            if (resBo != null && resBo.getProcessResult() == ProcessResultConstants.NORMAL) {
                result.setStat(ERROR_NORMAL);
            } else {
                result.setStat(ERROR);
            }
            if (resBo != null && resBo.getErrorNaiyo() != NullValueConstants.INT_NULL) {
                result.setErrorNaiyo(String.valueOf(resBo.getErrorNaiyo()));
                if (ERROR_NAIYO_DATA_NONE.equals(result.getErrorNaiyo())) {
                    result.setStat(ERROR_NORMAL);
                }
            } else {
                result.setErrorNaiyo(ERROR_NAIYO_SYSTEMERROR);
            }
            if (resBo != null && NullValueConstants.LONG_NULL != resBo.getTaiouRId()) {
                result.setTaiouRid(String.valueOf(resBo.getTaiouRId()));
            }
            // エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(FUNCTION_NAME,
                    newReq.getUserId(),
                    e);
            logHelper.writeLog();
            // 呼出し側のエラー電文にいる項目
            if (MHH.isDebug()) {
                MHH.debug("############################");
                MHH.debug("supportHistoryEntryChg : " + newReq.toString());
                MHH.debug("### RMI戻り値 ###");
                MHH.debug("ステータス " + result.getStat());
                MHH.debug("エラー内容 " + result.getErrorNaiyo());
                MHH.debug("対応履歴ID " + result.getTaiouRid());
                MHH.debug("############################");
            }
            return result;
        } catch (Exception e) {

            result.setStat(ERROR);
            result.setErrorNaiyo(ERROR_NAIYO_SYSTEMERROR);
            // エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(FUNCTION_NAME,
                    newReq.getUserId(),
                    new BusinessComponentException(e.getMessage()));
            logHelper.writeLog();
            // 呼出し側のエラー電文にいる項目
            if (MHH.isDebug()) {
                MHH.debug("############################");
                MHH.debug("supportHistoryEntryChg : " + newReq.toString());
                MHH.debug("### RMI戻り値 ###");
                MHH.debug("ステータス " + result.getStat());
                MHH.debug("エラー内容 " + result.getErrorNaiyo());
                MHH.debug("対応履歴ID " + result.getTaiouRid());
                MHH.debug("############################");
            }
            return result;
        }

        if (MHH.isDebug()) {
            MHH.debug("### RMI戻り値 ###");
            MHH.debug("ステータス " + result.getStat());
            MHH.debug("エラー内容 " + result.getErrorNaiyo());
            MHH.debug("対応履歴ID " + result.getTaiouRid());
        }

        // 終了ログを出力する
        writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME);

        if (MHH.isDebug()) {
            MHH.debug("############################");
            MHH.debug("End " + this.getClass().getName()
                    + " supportHistoryEntryChg");
            MHH.debug("############################");
        }
        return result;
    }

    /**
     * <p>[概 要] リモートメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReq リモートでやり取りするオブジェクト
     * @return レスポンスBO
     * @throws RemoteException 通信関連の例外の場合
     */
    public ResSupportInfoEndDelete supportInfoEndDelete(ReqSupportInfoEndDelete newReq) throws RemoteException {

        if (MHH.isDebug()) {
            MHH.debug("############################");
            MHH.debug("Start " + this.getClass().getName()
                    + " supportInfoEndDelete");
            MHH.debug("supportInfoEndDelete : " + newReq.toString());
            MHH.debug("############################");
        }
        // コンポーネントコンテキストにセット
        BusinessComponentContext context = new BusinessComponentContext();
        // 対応基本TBL登録･更新,対応履歴登録・更新用BO
        SComSupportStatusChgAndDelBO reqBo = new SComSupportStatusChgAndDelBO();

        ResSupportInfoEndDelete result = new ResSupportInfoEndDelete();

        // 開始ログを出力する
        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME);

        try {
            boolean flg = chk(newReq);
            if (!flg) {
                result.setErrorNaiyo(ERROR_NAIYO_INDISPENSABLE);
                result.setStat(ERROR);
                return result;
            }
            reqBo.setSenderIpAddress(newReq.getIpAddress());
            reqBo.setSenderFunctionId(newReq.getFrameId());
            reqBo.setPersonalUserId(newReq.getUserId());
            reqBo.setUserId(newReq.getUserId());
            reqBo.setOpcSbtCd(Integer.parseInt(newReq.getOpcSbtCd()));
            reqBo.setPersonalUserName(newReq.getUserName());
            reqBo.setCompanyNm(newReq.getCompanyNm());
            reqBo.setBusyoNm(newReq.getBusyoNm());
            if (newReq.getReqSbtCd() != null) {
                reqBo.setReqSbtCd(Integer.parseInt(newReq.getReqSbtCd()));
            } else {
                reqBo.setReqSbtCd(NullValueConstants.INT_NULL);
            }

            reqBo.setTaiouEndKnm(newReq.getTaiouEndKnm());
            reqBo.setTaiouEndBnm(newReq.getTaiouEndBnm());
            reqBo.setTaiouEndNm(newReq.getTaiouEndNm());
            if (newReq.getUpdUserkbnCd() != null) {
                reqBo.setUserKbnCd(Integer.parseInt(newReq.getUpdUserkbnCd()));
            } else {
                reqBo.setUserKbnCd(NullValueConstants.INT_NULL);
            }
            if (newReq.getUpdSitenCd() != null) {
                reqBo.setUpdSitenCd(Integer.parseInt(newReq.getUpdSitenCd()));
            } else {
                reqBo.setUpdSitenCd(NullValueConstants.INT_NULL);
            }

            String[] taiouId = newReq.getTaiouId();
            long[] taiouIdList = null;
            if (taiouId != null) {
                taiouIdList = new long[taiouId.length];
                for (int i = 0; i < taiouId.length; i++) {
                    taiouIdList[i] = Long.parseLong(taiouId[i]);
                }
                reqBo.setTaiouIdList(taiouIdList);
            }

            String[] taiouRid = newReq.getTaiouRid();
            long[] taiouRidList = null;
            if (taiouRid != null) {
                taiouRidList = new long[taiouRid.length];
                for (int i = 0; i < taiouRid.length; i++) {
                    taiouRidList[i] = Long.parseLong(taiouRid[i]);
                }
                reqBo.setTaiouRidList(taiouRidList);
            }

            //CWK2-0158PT2,CWK2-0159PT2 追加開始
            reqBo.setSingleTransactionFlg(true);
            //CWK2-0158PT2,CWK2-0159PT2 追加終了

            //ビジネスオブジェクトの格納
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBo);
            SComSupportStatusChgAndDelBT bt = new SComSupportStatusChgAndDelBT(context);

            bt.action();

            SComSupportStatusChgAndDelBO resBo = (SComSupportStatusChgAndDelBO)
                context.get(ICsMessage.RESPONSE_MESSAGE_KEY);


            result.setStat(ResSupportInfoEndDelete.STAT_ABORTED);
            String errCd = null;
            if (resBo != null) {
                errCd = resBo.getProcessResult();
            }

            if (errCd == null) {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_ABORTED);
            } else if (errCd.equals(ProcessResultConstants.NORMAL)) {
                result.setStat(ResSupportInfoEndDelete.STAT_NORMAL);
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_NORMAL);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_NO_DATA_UPDATED)) {
                result.setStat(ResSupportInfoEndDelete.STAT_NORMAL);
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_NO_TARGET);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_NO_DATA_DELETED)) {
                result.setStat(ResSupportInfoEndDelete.STAT_NORMAL);
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_NO_TARGET);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_AUTH_NONE)) {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_NOAUTH);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_SVRE)) {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_GEKIJIN);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_DB_FAIL)) {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_DB);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_LOCK_FAIL)) {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_LOCK);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_INVALID_PARAM)) {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_INPUT_REQUIRED);
            } else {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_ABORTED);
            }

        } catch (EscapeBusinessComponentException e) {

            SComSupportStatusChgAndDelBO resBo = (SComSupportStatusChgAndDelBO)
                context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            result.setStat(ResSupportInfoEndDelete.STAT_ABORTED);
            String errCd = null;
            if (resBo != null) {
                errCd = resBo.getProcessResult();
            }

            if (errCd == null) {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_ABORTED);
            } else if (errCd.equals(ProcessResultConstants.NORMAL)) {
                result.setStat(ResSupportInfoEndDelete.STAT_NORMAL);
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_NORMAL);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_NO_DATA_UPDATED)) {
                result.setStat(ResSupportInfoEndDelete.STAT_NORMAL);
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_NO_TARGET);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_NO_DATA_DELETED)) {
                result.setStat(ResSupportInfoEndDelete.STAT_NORMAL);
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_NO_TARGET);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_AUTH_NONE)) {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_NOAUTH);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_SVRE)) {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_GEKIJIN);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_DB_FAIL)) {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_DB);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_LOCK_FAIL)) {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_LOCK);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_INVALID_PARAM)) {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_INPUT_REQUIRED);
            } else {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_ABORTED);
            }

            // CWK2-0158PT2,CWK2-0159PT2 追加開始
            // 呼出し側のエラー電文にいる項目..
            if (MHH.isDebug()) {
                MHH.debug("############################");
                MHH.debug("supportInfoEndDelete : " + newReq.toString());
                MHH.debug("### RMI戻り値 ###");
                MHH.debug("ステータス " + result.getStat());
                MHH.debug("エラー内容 " + result.getErrorNaiyo());
                MHH.debug("############################");
            }
            //CWK2-0158PT2,CWK2-0159PT2 開始終了
            return result;
        } catch (BusinessComponentException e) {

            SComSupportStatusChgAndDelBO resBo = (SComSupportStatusChgAndDelBO)
                context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            result.setStat(ResSupportInfoEndDelete.STAT_ABORTED);
            String errCd = null;
            if (resBo != null) {
                errCd = resBo.getProcessResult();
            }

            if (errCd == null) {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_ABORTED);
            } else if (errCd.equals(ProcessResultConstants.NORMAL)) {
                result.setStat(ResSupportInfoEndDelete.STAT_NORMAL);
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_NORMAL);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_NO_DATA_UPDATED)) {
                result.setStat(ResSupportInfoEndDelete.STAT_NORMAL);
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_NO_TARGET);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_NO_DATA_DELETED)) {
                result.setStat(ResSupportInfoEndDelete.STAT_NORMAL);
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_NO_TARGET);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_AUTH_NONE)) {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_NOAUTH);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_SVRE)) {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_GEKIJIN);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_DB_FAIL)) {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_DB);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_LOCK_FAIL)) {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_LOCK);
            } else if (errCd.equals(SComSupportStatusChgAndDelBO.ERROR_INVALID_PARAM)) {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_INPUT_REQUIRED);
            } else {
                result.setErrorNaiyo(ResSupportInfoEndDelete.ERRORNAIYO_ABORTED);
            }

            // エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(FUNCTION_NAME,
                    newReq.getUserId(),
                    e);
            logHelper.writeLog();
            // 呼出し側のエラー電文にいる項目..
            result.editAsFatalErrorMessage();
            if (MHH.isDebug()) {
                MHH.debug("############################");
                MHH.debug("supportInfoEndDelete : " + newReq.toString());
                MHH.debug("### RMI戻り値 ###");
                MHH.debug("ステータス " + result.getStat());
                MHH.debug("エラー内容 " + result.getErrorNaiyo());
                MHH.debug("############################");
            }
            return result;
        } catch (Exception e) {

            result.setStat(ERROR);
            result.setErrorNaiyo(ERROR_NAIYO_SYSTEMERROR);
            // エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(FUNCTION_NAME,
                    newReq.getUserId(),
                    new BusinessComponentException(e.getMessage()));
            logHelper.writeLog();
            // 呼出し側のエラー電文にいる項目
            if (MHH.isDebug()) {
                MHH.debug("############################");
                MHH.debug("supportInfoEndDelete : " + newReq.toString());
                MHH.debug("### RMI戻り値 ###");
                MHH.debug("ステータス " + result.getStat());
                MHH.debug("エラー内容 " + result.getErrorNaiyo());
                MHH.debug("############################");
            }
            return result;
        }

        if (MHH.isDebug()) {
            MHH.debug("### RMI戻り値 ###");
            MHH.debug("ステータス " + result.getStat());
            MHH.debug("エラー内容 " + result.getErrorNaiyo());
        }

        // 終了ログを出力する
        writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME);

        if (MHH.isDebug()) {
            MHH.debug("############################");
            MHH.debug("End " + this.getClass().getName()
                    + " supportInfoEndDelete");
            MHH.debug("############################");
        }
        return result;
    }

    /**
     * <p>[概 要] Stringの配列からIntの配列で変換する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param stringArray 指定配列
     * @return 変換結果
     */
    private int[] chArrayInt(String[] stringArray) {

        if (stringArray == null) {
            return null;
        }
        int[] intArray = new int[stringArray.length];

        for (int i = 0; i < stringArray.length; i++) {
            intArray[i] = Integer.parseInt(stringArray[i]);
        }
        return intArray;
    }

    /**
     * <p>[概 要] Stringの配列からlongの配列で変換する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param stringArray 指定配列
     * @return 変換結果
     */
    private long[] chArrayLong(String[] stringArray) {

        if (stringArray == null) {
            return null;
        }
        long[] longArray = new long[stringArray.length];

        for (int i = 0; i < stringArray.length; i++) {
            if (isNumeric(stringArray[i])) {
                longArray[i] = Long.parseLong(stringArray[i]);
            } else {
                longArray[i] = NullValueConstants.LONG_NULL;
            }
        }
        return longArray;
    }

    /**
     * <p>[概 要] 共通フィールドの必須チェック。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBo 共通フィールド
     * @return 判断結果
     */
    private boolean chk(AbstractRmiRequestMessage reqBo) {

       boolean flg = true;

       if (reqBo.getIpAddress() == null) {
           if (MHH.isDebug()) {
            MHH.debug(" IP アドレスは必須項目です。");
            }
           flg = false;
       } else if (reqBo.getSessIdFrameId() == null) {
            if (MHH.isDebug()) {
            MHH.debug(" セッション ID + 画面 IDは必須項目です。");
            }
            flg = false;
       } else if (reqBo.getUserId() == null) {
           if (MHH.isDebug()) {
            MHH.debug(" ユーザ IDは必須項目です。");
            }
            flg = false;
       } else if (reqBo.getOpcSbtCd() == null) {
           if (MHH.isDebug()) {
            MHH.debug(" 東西 OPC 識別 CDは必須項目です。");
            }
            flg = false;
       } else if (reqBo.getUserName() == null) {
           if (MHH.isDebug()) {
            MHH.debug(" ユーザ名称は必須項目です。");
            }
            flg = false;
       }
       return flg;
    }

    /**
     * <p>[概 要] 指定文字列が数値型判定。</p>
     * <p>[詳 細] 指定文字列が数値型に変換可能かを判定する。</p>
     * <p>[備 考] true:変更可
     *            false:変更不可</p>
     * @return 判定結果
     * @param strValue 指定文字列
     */
    private static boolean isNumeric(String strValue) {

        if (strValue == null ||  strValue.equals("")) {
            return false;
        }
        Pattern pattern = Pattern.compile("\\d+");
        Matcher matcher = pattern.matcher(strValue);
        return matcher.matches();
    }

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名。
     * @param messageId メッセージＩＤ
     * @param className クラスの名
     */
    public void writeLog(BusinessComponentContext context, String functionName, String messageId, String className) {
        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setExecutorName(functionName);
        logHelper.setMessageValues(valuse);
        logHelper.setMessageId(messageId);
        logHelper.writeLog();
    }
}

/*
 * $Log: SupportInfoEntry.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
