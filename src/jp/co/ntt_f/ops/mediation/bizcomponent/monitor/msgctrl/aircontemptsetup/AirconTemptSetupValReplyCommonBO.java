package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.message.eis.common.items.ChNo;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.JyotaiCd;
import jp.co.ntt_f.ops.message.eis.common.items.Ondo;
import jp.co.ntt_f.ops.message.eis.common.items.OndoSet;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.common.items.ShoriNo;
import jp.co.ntt_f.ops.message.eis.common.items.Uketuke;
import jp.co.ntt_f.ops.message.eis.common.items.UntnCd;
import jp.co.ntt_f.ops.message.eis.common.items.ZoneNo;
import jp.co.ntt_f.ops.message.eis.mure.AirconTemptSetupValChgReplyMsgMACS3BO;
import jp.co.ntt_f.ops.message.eis.mure.AirconTemptSetupValChgReplyMsgMACS4BO;
import jp.co.ntt_f.ops.message.eis.mure.AirconTemptSetupValGetReplyMsgMACS3BO;
import jp.co.ntt_f.ops.message.eis.mure.AirconTemptSetupValGetReplyMsgMACS4BO;
import jp.co.ntt_f.ops.message.eis.mure.AirconTemptSetupValTrblMsgMACS3BO;
import jp.co.ntt_f.ops.message.eis.mure.AirconTemptSetupValTrblMsgMACS4BO;
import jp.co.ntt_f.ops.message.eis.mure.group.AirconTemptSetupValChgReplyMsgMACS3Group;
import jp.co.ntt_f.ops.message.eis.mure.group.AirconTemptSetupValChgReplyMsgMACS4Group;
import jp.co.ntt_f.ops.message.eis.mure.group.AirconTemptSetupValGetReplyMsgMACS3Group;
import jp.co.ntt_f.ops.message.eis.mure.group.AirconTemptSetupValGetReplyMsgMACS4Group;
import jp.co.ntt_f.ops.message.eis.mure.items.SteHukaCd;


/**
 * <p>[概 要] 空調温度設定値情報応答電文の共通項目クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class AirconTemptSetupValReplyCommonBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupValReplyCommonBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * MACS3かどうかを示すフラグです。
     */
    private boolean isMacs3 = false;

    /**
     * 業務識別子です。
     */
    private String businessId;

    /**
     * ユーザ ID です。
     */
    private String userId;

    /**
     * IP アドレスです。
     */
    private String ipAddress;

    /**
     * センタ接続装置 ID です。
     */
    private CenterDivId centerDivId = CenterDivId.NULL;

    /**
     * 東西 OPC 識別コードです。
     */
    private OpcSbtCd opcSbtCd = OpcSbtCd.NULL;

    /**
     * RE・UA 番号です。
     */
    private REUANo reUaNo = REUANo.NULL;

    /**
     * 時計情報です。
     */
    private ClockInfo clockInfo = ClockInfo.NULL;

    /**
     * 処理結果です。
     */
    private ProcResult procResult = ProcResult.NULL;

    /**
     * エラーコードです。
     */
    private ErrCd errCd = ErrCd.NULL;

    /**
     * チャネル番号です。
     */
    private ChNo chNo = ChNo.NULL;

    /**
     * 処理番号です。
     */
    private ShoriNo shoriNo = ShoriNo.NULL;

    /**
     * ゾーン番号です。
     */
    private ZoneNo zoneNo = ZoneNo.NULL;

    /**
     * 受付結果です。
     */
    private Uketuke uketuke = Uketuke.NULL;

    /**
     * 室内温度です。
     */
    private Ondo ondo = Ondo.NULL;

    /**
     * 運転モードです。
     */
    private UntnCd untnCd = UntnCd.NULL;

    /**
     * 設定不可情報です。
     */
    private SteHukaCd steHukaCd = SteHukaCd.NULL;

    /**
     * 繰り返し部のリストです。
     */
    private ArrayList groupList;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 空調温度設定値情報応答電文項目をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 空調温度設定値情報応答電文（ＭＡＣＳⅢ）
     */
    public AirconTemptSetupValReplyCommonBO(AirconTemptSetupValGetReplyMsgMACS3BO bo) {

        isMacs3     = true;
        businessId  = bo.getBusinessId().getValue();
        userId      = bo.getUserId();
        centerDivId = bo.getCenterDivId();
        opcSbtCd    = bo.getOpcSbtCd();
        reUaNo      = bo.getReUaNo();
        clockInfo   = bo.getClockInfo();
        procResult  = bo.getProcResult();
        errCd       = bo.getErrCd();
        chNo        = bo.getChNo();
        shoriNo     = bo.getShoriNo();
        zoneNo      = bo.getZoneNo();
        uketuke   = bo.getUketuke();
        ondo        = bo.getOndo();
        groupList = new ArrayList();
        int cnt = bo.getGroupList().size();
        if (cnt > 0) {
            for (int i = 0; i < cnt; i++) {
                groupList.add(new AirconTemptSetupValInfoReplyCommonGroup(
                        (AirconTemptSetupValGetReplyMsgMACS3Group)bo.getGroupList().get(i)));
            }
        }
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 空調温度設定値情報応答電文項目をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 空調温度設定値情報応答電文（ＭＡＣＳⅣ）
     */
    public AirconTemptSetupValReplyCommonBO(AirconTemptSetupValGetReplyMsgMACS4BO bo) {

        isMacs3     = false;
        businessId  = bo.getBusinessId().getValue();
        userId      = bo.getUserId();
        centerDivId = bo.getCenterDivId();
        opcSbtCd    = bo.getOpcSbtCd();
        reUaNo      = bo.getReUaNo();
        clockInfo   = bo.getClockInfo();
        procResult  = bo.getProcResult();
        errCd       = bo.getErrCd();
        chNo        = bo.getChNo();
        shoriNo     = bo.getShoriNo();
        zoneNo      = bo.getZoneNo();
        uketuke   = bo.getUketuke();
        ondo        = bo.getOndo();
        untnCd      = bo.getUntnCd();
        groupList = new ArrayList();
        int cnt = bo.getGroupList().size();
        if (cnt > 0) {
            for (int i = 0; i < cnt; i++) {
                groupList.add(new AirconTemptSetupValInfoReplyCommonGroup(
                        (AirconTemptSetupValGetReplyMsgMACS4Group)bo.getGroupList().get(i)));
            }
        }
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 空調温度設定値変更応答電文項目をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 空調温度設定値変更応答電文（ＭＡＣＳⅢ）
     */
    public AirconTemptSetupValReplyCommonBO(AirconTemptSetupValChgReplyMsgMACS3BO bo) {

        isMacs3     = true;
        businessId  = bo.getBusinessId().getValue();
        userId      = bo.getUserId();
        centerDivId = bo.getCenterDivId();
        opcSbtCd    = bo.getOpcSbtCd();
        reUaNo      = bo.getReUaNo();
        clockInfo   = bo.getClockInfo();
        procResult  = bo.getProcResult();
        errCd       = bo.getErrCd();
        chNo        = bo.getChNo();
        shoriNo     = bo.getShoriNo();
        zoneNo      = bo.getZoneNo();
        uketuke   = bo.getUketuke();
        groupList = new ArrayList();
        int cnt = bo.getGroupList().size();
        if (cnt > 0) {
            for (int i = 0; i < cnt; i++) {
                groupList.add(new AirconTemptSetupValInfoReplyCommonGroup(
                        (AirconTemptSetupValChgReplyMsgMACS3Group)bo.getGroupList().get(i)));
            }
        }
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 空調温度設定値変更応答電文項目をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 空調温度設定値変更応答電文（ＭＡＣＳⅣ）
     */
    public AirconTemptSetupValReplyCommonBO(AirconTemptSetupValChgReplyMsgMACS4BO bo) {

        isMacs3     = false;
        businessId  = bo.getBusinessId().getValue();
        userId      = bo.getUserId();
        centerDivId = bo.getCenterDivId();
        opcSbtCd    = bo.getOpcSbtCd();
        reUaNo      = bo.getReUaNo();
        clockInfo   = bo.getClockInfo();
        procResult  = bo.getProcResult();
        errCd       = bo.getErrCd();
        chNo        = bo.getChNo();
        shoriNo     = bo.getShoriNo();
        zoneNo      = bo.getZoneNo();
        uketuke   = bo.getUketuke();
        groupList = new ArrayList();
        int cnt = bo.getGroupList().size();
        if (cnt > 0) {
            for (int i = 0; i < cnt; i++) {
                groupList.add(new AirconTemptSetupValInfoReplyCommonGroup(
                        (AirconTemptSetupValChgReplyMsgMACS4Group)bo.getGroupList().get(i)));
            }
        }
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 空調温度設定値異常電文項目をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 空調温度設定値異常応答電文（ＭＡＣＳⅢ）
     */
    public AirconTemptSetupValReplyCommonBO(AirconTemptSetupValTrblMsgMACS3BO bo) {

        isMacs3     = true;
        businessId  = bo.getBusinessId().getValue();
        userId      = bo.getUserId();
        ipAddress   = bo.getIpAddress();
        centerDivId = bo.getCenterDivId();
        opcSbtCd    = bo.getOpcSbtCd();
        reUaNo      = bo.getReUaNo();
        clockInfo   = bo.getClockInfo();
        procResult  = bo.getProcResult();
        errCd       = bo.getErrCd();
        chNo        = bo.getChNo();
        shoriNo     = bo.getShoriNo();
        zoneNo      = bo.getZoneNo();
        steHukaCd   = bo.getSteHukaCd();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 空調温度設定値異常電文項目をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 空調温度設定値異常応答電文（ＭＡＣＳⅣ）
     */
    public AirconTemptSetupValReplyCommonBO(AirconTemptSetupValTrblMsgMACS4BO bo) {

        isMacs3     = false;
        businessId  = bo.getBusinessId().getValue();
        userId      = bo.getUserId();
        ipAddress   = bo.getIpAddress();
        centerDivId = bo.getCenterDivId();
        opcSbtCd    = bo.getOpcSbtCd();
        reUaNo      = bo.getReUaNo();
        clockInfo   = bo.getClockInfo();
        procResult  = bo.getProcResult();
        errCd       = bo.getErrCd();
        chNo        = bo.getChNo();
        shoriNo     = bo.getShoriNo();
        zoneNo      = bo.getZoneNo();
        steHukaCd   = bo.getSteHukaCd();
    }

    /**
     * <p>[概 要] MACS3を示すフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MACS3を示すフラグ
     */
    public boolean isMacs3() {

        return isMacs3;
    }

    /**
     * <p>[概 要] 業務識別子を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業務識別子
     */
    public String getBusinessId() {

        return businessId;
    }

    /**
     * <p>[概 要] ユーザ ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ ID
     */
    public String getUserId() {

        return userId;
    }

    /**
     * <p>[概 要] IP アドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IP アドレス
     */
    public String getIpAddress() {

        return ipAddress;
    }

    /**
     * <p>[概 要] センタ接続装置 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置 ID
     */
    public CenterDivId getCenterDivId() {

        return centerDivId;
    }

    /**
     * <p>[概 要] 東西 OPC 識別コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 識別コード
     */
    public OpcSbtCd getOpcSbtCd() {

        return opcSbtCd;
    }

    /**
     * <p>[概 要] RE・UA 番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return RE・UA 番号
     */
    public REUANo getReUaNo() {

        return reUaNo;
    }

    /**
     * <p>[概 要] 時計情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時計情報
     */
    public ClockInfo getClockInfo() {

        return clockInfo;
    }

    /**
     * <p>[概 要] 処理結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public ProcResult getProcResult() {

        return procResult;
    }

    /**
     * <p>[概 要] エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラーコード
     */
    public ErrCd getErrCd() {

        return errCd;
    }

    /**
     * <p>[概 要] チャネル番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チャネル番号
     */
    public ChNo getChNo() {

        return chNo;
    }

    /**
     * <p>[概 要] 処理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public ShoriNo getShoriNo() {

        return shoriNo;
    }

    /**
     * <p>[概 要] ゾーン番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ゾーン番号
     */
    public ZoneNo getZoneNo() {

        return zoneNo;
    }

    /**
     * <p>[概 要] 受付結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受付結果
     */
    public Uketuke getUketuke() {

        return uketuke;
    }

    /**
     * <p>[概 要] 室内温度を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 室内温度
     */
    public Ondo getOndo() {

        return ondo;
    }

    /**
     * <p>[概 要] 運転モードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転モード
     */
    public UntnCd getUntnCd() {

        return untnCd;
    }

    /**
     * <p>[概 要] 設定不可情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定不可情報
     */
    public SteHukaCd getSteHukaCd() {

        return steHukaCd;
    }

    /**
     * <p>[概 要] 繰り返し部のリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し部のリスト
     */
    public ArrayList getGroupList() {
        return groupList;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("isMacs3 = ");
        sb.append(isMacs3);
        sb.append(", businessId = ");
        sb.append(businessId);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", ipAddress = ");
        sb.append(ipAddress);
        sb.append(", centerDivId = ");
        sb.append(centerDivId);
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", reUaNo = ");
        sb.append(reUaNo);
        sb.append(", clockInfo = ");
        sb.append(clockInfo);
        sb.append(", procResult = ");
        sb.append(procResult);
        sb.append(", errCd = ");
        sb.append(errCd);
        sb.append(", chNo = ");
        sb.append(chNo);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);
        sb.append(", zoneNo = ");
        sb.append(zoneNo);
        sb.append(", uketuke = ");
        sb.append(uketuke);
        sb.append(", ondo = ");
        sb.append(ondo);
        sb.append(", untnCd = ");
        sb.append(untnCd);
        sb.append(", steHukaCd = ");
        sb.append(steHukaCd);
        sb.append(", groupList = ");
        if (groupList != null) {
            sb.append("{");
            for (int i = 0; i < groupList.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append(groupList.get(i));
            }
            sb.append("}");
        } else {
            sb.append(groupList);
        }

        return new String(sb);
    }

    /**
     * <p>[概 要] 共通項目の繰り返し部を表現します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 原口 雅則
     */
    class AirconTemptSetupValInfoReplyCommonGroup {

        /**
         * 状態情報です。
         */
        private JyotaiCd jyotaiCd;

        /**
         * 温度設定値です。
         */
        private OndoSet ondoSet;

        /**
         * 温度設定値（吸込み）です。
         */
        private OndoSet ondoSetS;

        /**
         * 温度設定値（吹出し）です。
         */
        private OndoSet ondoSetH;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 空調温度設定値情報応答電文繰り返し項目をコピーします。</p>
         * <p>[備 考] 特にありません。</p>
         * @param group 空調温度設定値情報応答電文繰り返し部分
         */
        public AirconTemptSetupValInfoReplyCommonGroup(AirconTemptSetupValGetReplyMsgMACS3Group group) {

            jyotaiCd = group.getJyotaiCd();
            ondoSet  = group.getOndoSet();
        }

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 空調温度設定値情報応答電文（ＭＡＣＳⅣ）繰り返し項目をコピーします。</p>
         * <p>[備 考] 特にありません。</p>
         * @param group 空調温度設定値情報応答電文（ＭＡＣＳⅣ）繰り返し部分
         */
        public AirconTemptSetupValInfoReplyCommonGroup(AirconTemptSetupValGetReplyMsgMACS4Group group) {

            jyotaiCd = group.getJyotaiCd();
            ondoSetS = group.getOndoSetS();
            ondoSetH = group.getOndoSetH();

        }

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 空調温度設定値情報応答電文繰り返し項目をコピーします。</p>
         * <p>[備 考] 特にありません。</p>
         * @param group 空調温度設定値情報応答電文繰り返し部分
         */
        public AirconTemptSetupValInfoReplyCommonGroup(AirconTemptSetupValChgReplyMsgMACS3Group group) {

            ondoSet  = group.getOndoSet();
        }

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 空調温度設定値情報応答電文（ＭＡＣＳⅣ）繰り返し項目をコピーします。</p>
         * <p>[備 考] 特にありません。</p>
         * @param group 空調温度設定値情報応答電文（ＭＡＣＳⅣ）繰り返し部分
         */
        public AirconTemptSetupValInfoReplyCommonGroup(AirconTemptSetupValChgReplyMsgMACS4Group group) {

            ondoSet  = group.getOndoSet();

        }

        /**
         * <p>[概 要] 状態情報を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 状態情報
         */
        public JyotaiCd getJyotaiCd() {
            return jyotaiCd;
        }

        /**
         * <p>[概 要] 温度設定値を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 温度設定値
         */
        public OndoSet getOndoSet() {
            return ondoSet;
        }

        /**
         * <p>[概 要] 温度設定値（吸込み）を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 温度設定値（吸込み）
         */
        public OndoSet getOndoSetS() {
            return ondoSetS;
        }

        /**
         * <p>[概 要] 温度設定値（吹出し）を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 温度設定値（吹出し）
         */
        public OndoSet getOndoSetH() {
            return ondoSetH;
        }

        /**
         * <p>[概 要] オブジェクトの文字列表現を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return オブジェクトの文字列表現
         */
        public String toString() {

            StringBuffer sb = new StringBuffer();

            sb.append("{");
            sb.append("jyotaiCd = ");
            sb.append(jyotaiCd);
            sb.append(", ondoSet = ");
            sb.append(ondoSet);
            sb.append(", ondoSetS = ");
            sb.append(ondoSetS);
            sb.append(", ondoSetH = ");
            sb.append(ondoSetH);
            sb.append("}");

            return sb.toString();

        }
    }
}

/*
 * $Log: AirconTemptSetupValReplyCommonBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
