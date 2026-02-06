
package jp.co.ntt_f.ops.message.eis.node.common;

import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.message.eis.node.group.CommonAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.items.AutoDevFlg;
import jp.co.ntt_f.ops.message.eis.node.items.AutoTaioFlg;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.BillRid;
import jp.co.ntt_f.ops.message.eis.node.items.BlrankCd;
import jp.co.ntt_f.ops.message.eis.node.items.EigyoCd;
import jp.co.ntt_f.ops.message.eis.node.items.EigyoRid;
import jp.co.ntt_f.ops.message.eis.node.items.FloorCd;
import jp.co.ntt_f.ops.message.eis.node.items.FloorNm;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSibtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihodtSbt;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtNm;
import jp.co.ntt_f.ops.message.eis.node.items.KsouchiRid;
import jp.co.ntt_f.ops.message.eis.node.items.MbFlg;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.message.eis.node.items.ScCd;
import jp.co.ntt_f.ops.message.eis.node.items.ScRid;
import jp.co.ntt_f.ops.message.eis.node.items.SinsetuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjgbuCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjghbCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjgshCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnjgshRid;
import jp.co.ntt_f.ops.message.eis.node.items.SisnkaiCd;
import jp.co.ntt_f.ops.message.eis.node.items.SisnkaiRid;
import jp.co.ntt_f.ops.message.eis.node.items.SitenCd;
import jp.co.ntt_f.ops.message.eis.node.items.SitenRid;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiCd;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiNm;
import jp.co.ntt_f.ops.message.eis.node.items.TidenMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.TikitansiSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.UnitSu;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;

/**
 * <p>[概 要] 電文項目を集約した電文項目を表現するクラスの監視業務部分の実装です。</p>
 * <p>[詳 細] 警報情報を扱うすべての集約した電文項目オブジェクトに継承されます。
 *            このクラスでは、共通警報情報の定義を行っています。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public abstract class AbstractAlarmInfoGroup extends AbstractCompositeItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractAlarmInfoGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 共通警報情報です。
     */
    protected CommonAlarmInfoGroup commonAlarmInfo = new CommonAlarmInfoGroup();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractAlarmInfoGroup() {
        super();
    }

    /**
     * <p>[概 要] 共通警報情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共通警報情報
     */
    public final CommonAlarmInfoGroup getCommonAlarmInfo() {
        return commonAlarmInfo;
    }

    /**
     * <p>[概 要] 共通警報情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommonAlarmInfo 共通警報情報
     */
    public final void setCommonAlarmInfo(CommonAlarmInfoGroup newCommonAlarmInfo) {
        this.commonAlarmInfo = newCommonAlarmInfo;
    }

    /**
     * <p>[概 要] 電文種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return msgKind 電文種別
     */
    public final MsgKind getMsgKind() {
        return commonAlarmInfo.getMsgKind();
    }

    /**
     * <p>[概 要] 電文種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msgKind 電文種別
     */
    public final void setMsgKind(MsgKind msgKind) {
        this.commonAlarmInfo.setMsgKind(msgKind);
    }


    /**
     * <p>[概 要] 発生・復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧フラグ
     */
    public final HeHuFlg getHeHuFlg() {
        return commonAlarmInfo.getHeHuFlg();
    }

    /**
     * <p>[概 要] 発生・復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param heHuFlg 発生・復旧フラグ
     */
    public final void setHeHuFlg(HeHuFlg heHuFlg) {
        this.commonAlarmInfo.setHeHuFlg(heHuFlg);
    }

    /**
     * <p>[概 要] 警報内容ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihouCd 警報内容ＣＤ
     */
    public final KeihouCd getKeihouCd() {
        return commonAlarmInfo.getKeihouCd();
    }

    /**
     * <p>[概 要] 警報内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihouCd 警報内容ＣＤ
     */
    public final void setKeihouCd(KeihouCd keihouCd) {
        this.commonAlarmInfo.setKeihouCd(keihouCd);
    }

    /**
     * <p>[概 要] 警報内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihouNm 警報内容名称
     */
    public final KeihouNm getKeihouNm() {
        return commonAlarmInfo.getKeihouNm();
    }

    /**
     * <p>[概 要] 警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihouNm 警報内容名称
     */
    public final void setKeihouNm(KeihouNm keihouNm) {
        this.commonAlarmInfo.setKeihouNm(keihouNm);
    }

    /**
     * <p>[概 要] 警報種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihouSbtCd 警報種別ＣＤ
     */
    public final KeihouSbtCd getKeihouSbtCd() {
        return commonAlarmInfo.getKeihouSbtCd();
    }

    /**
     * <p>[概 要] 警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihouSbtCd 警報種別ＣＤ
     */
    public final void setKeihouSbtCd(KeihouSbtCd keihouSbtCd) {
        this.commonAlarmInfo.setKeihouSbtCd(keihouSbtCd);
    }

    /**
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihouSbtNm 警報種別名称
     */
    public final KeihouSbtNm getKeihouSbtNm() {
        return commonAlarmInfo.getKeihouSbtNm();
    }

    /**
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihouSbtNm 警報種別名称
     */
    public final void setKeihouSbtNm(KeihouSbtNm keihouSbtNm) {
        this.commonAlarmInfo.setKeihouSbtNm(keihouSbtNm);
    }

    /**
     * <p>[概 要] 警報識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihoSibtCd 警報識別ＣＤ
     */
    public final KeihoSibtCd getKeihoSibtCd() {
        return commonAlarmInfo.getKeihoSibtCd();
    }

    /**
     * <p>[概 要] 警報識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報識別ＣＤ
     */
    public final void setKeihoSibtCd(KeihoSibtCd keihoSibtCd) {
        this.commonAlarmInfo.setKeihoSibtCd(keihoSibtCd);
    }

    /**
     * <p>[概 要] 警報日時識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihodtSbt 警報日時識別
     */
    public final KeihodtSbt getKeihodtSbt() {
        return commonAlarmInfo.getKeihodtSbt();
    }

    /**
     * <p>[概 要] 警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihodtSbt 警報日時識別
     */
    public final void setKeihodtSbt(KeihodtSbt keihodtSbt) {
        this.commonAlarmInfo.setKeihodtSbt(keihodtSbt);
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihoSistCd 警報識別詳細ＣＤ
     */
    public final KeihoSistCd getKeihoSistCd() {
        return commonAlarmInfo.getKeihoSistCd();
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSistCd 警報識別詳細ＣＤ
     */
    public final void setKeihoSistCd(KeihoSistCd keihoSistCd) {
        this.commonAlarmInfo.setKeihoSistCd(keihoSistCd);
    }

    /**
     * <p>[概 要] 地気端子種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return tikitansiSbtCd 地気端子種別ＣＤ
     */
    public final TikitansiSbtCd getTikitansiSbtCd() {
        return commonAlarmInfo.getTikitansiSbtCd();
    }

    /**
     * <p>[概 要] 地気端子種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tikitansiSbtCd 地気端子種別ＣＤ
     */
    public final void setTikitansiSbtCd(TikitansiSbtCd tikitansiSbtCd) {
        this.commonAlarmInfo.setTikitansiSbtCd(tikitansiSbtCd);
    }

    /**
     * <p>[概 要] 対応分類ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return taioubunruiCd 対応分類ＣＤ
     */
    public final TaioubunruiCd getTaioubunruiCd() {
        return commonAlarmInfo.getTaioubunruiCd();
    }

    /**
     * <p>[概 要] 対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param taioubunruiCd 対応分類ＣＤ
     */
    public final void setTaioubunruiCd(TaioubunruiCd taioubunruiCd) {
        this.commonAlarmInfo.setTaioubunruiCd(taioubunruiCd);
    }

    /**
     * <p>[概 要] 対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return taioubunruiNm 対応分類名称
     */
    public final TaioubunruiNm getTaioubunruiNm() {
        return commonAlarmInfo.getTaioubunruiNm();
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param taioubunruiNm 対応分類名称
     */
    public final void setTaioubunruiNm(TaioubunruiNm taioubunruiNm) {
        this.commonAlarmInfo.setTaioubunruiNm(taioubunruiNm);
    }

    /**
     * <p>[概 要] 停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return tidenMskFlg 停電マスクフラグ
     */
    public final TidenMskFlg getTidenMskFlg() {
        return commonAlarmInfo.getTidenMskFlg();
    }

    /**
     * <p>[概 要] 停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tidenMskFlg 停電マスクフラグ
     */
    public final void setTidenMskFlg(TidenMskFlg tidenMskFlg) {
        this.commonAlarmInfo.setTidenMskFlg(tidenMskFlg);
    }

    /**
     * <p>[概 要] 警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihoMskFlg 警報マスクフラグ
     */
    public final KeihoMskFlg getKeihoMskFlg() {
        return commonAlarmInfo.getKeihoMskFlg();
    }

    /**
     * <p>[概 要] 警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoMskFlg 警報マスクフラグ
     */
    public final void setKeihoMskFlg(KeihoMskFlg keihoMskFlg) {
        this.commonAlarmInfo.setKeihoMskFlg(keihoMskFlg);
    }

    /**
     * <p>[概 要] 自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動配信対象フラグ
     */
    public final AutoDevFlg getAutoDevFlg() {
        return commonAlarmInfo.getAutoDevFlg();
    }

    /**
     * <p>[概 要] 自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param autoDevFlg 自動配信対象フラグ
     */
    public final void setAutoDevFlg(AutoDevFlg autoDevFlg) {
        this.commonAlarmInfo.setAutoDevFlg(autoDevFlg);
    }

    /**
     * <p>[概 要] 自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動対応管理フラグ
     */
    public final AutoTaioFlg getAutoTaioFlg() {
        return commonAlarmInfo.getAutoTaioFlg();
    }

    /**
     * <p>[概 要] 自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param autoTaioFlg 自動対応管理フラグ
     */
    public final void setAutoTaioFlg(AutoTaioFlg autoTaioFlg) {
        this.commonAlarmInfo.setAutoTaioFlg(autoTaioFlg);
    }

    /**
     * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return mbFlg Ｍ系・簡易ＲＥ識別フラグ
     */
    public final MbFlg getMbFlg() {
        return commonAlarmInfo.getMbFlg();
    }

    /**
     * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mbFlg Ｍ系・簡易ＲＥ識別フラグ
     */
    public final void setMbFlg(MbFlg mbFlg) {
        this.commonAlarmInfo.setMbFlg(mbFlg);
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return XferId 情報転送装置ＩＤ
     */
    public final XferId getXferId() {
        return commonAlarmInfo.getXferId();
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param xferId 情報転送装置ＩＤ
     */
    public final void setXferId(XferId xferId) {
        this.commonAlarmInfo.setXferId(xferId);
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public final BillId getBillId() {
        return commonAlarmInfo.getBillId();
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルＩＤ
     */
    public final void setBillId(BillId billId) {
        this.commonAlarmInfo.setBillId(billId);
    }

    /**
     * <p>[概 要] ビル履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return billRid ビル履歴ＩＤ
     */
    public final BillRid getBillRid() {
        return commonAlarmInfo.getBillRid();
    }

    /**
     * <p>[概 要] ビル履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billRid ビル履歴ＩＤ
     */
    public final void setBillRid(BillRid billRid) {
        this.commonAlarmInfo.setBillRid(billRid);
    }

    /**
     * <p>[概 要] ビルランクＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return blrankCd ビルランクＣＤ
     */
    public final BlrankCd getBlrankCd() {
        return commonAlarmInfo.getBlrankCd();
    }

    /**
     * <p>[概 要] ビルランクＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param blrankCd ビルランクＣＤ
     */
    public final void setBlrankCd(BlrankCd blrankCd) {
        this.commonAlarmInfo.setBlrankCd(blrankCd);
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sisnkaiBkRid 資産管理会社履歴ＩＤ（ビル）
     */
    public final SisnkaiRid getSisnkaiBkRid() {
        return commonAlarmInfo.getSisnkaiBkRid();
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sisnkaiBkRid 資産管理会社履歴ＩＤ（ビル）
     */
    public final void setSisnkaiBkRid(SisnkaiRid sisnkaiBkRid) {
        this.commonAlarmInfo.setSisnkaiBkRid(sisnkaiBkRid);
    }

    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sotiId 監視装置ＩＤ
     */
    public final SotiId getSotiId() {
        return commonAlarmInfo.getSotiId();
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiId 監視装置ＩＤ
     */
    public final void setSotiId(SotiId sotiId) {
        this.commonAlarmInfo.setSotiId(sotiId);
    }

    /**
     * <p>[概 要] 監視装置履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ksouchiRid 監視装置履歴ＩＤ
     */
    public final KsouchiRid getKsouchiRid() {
        return commonAlarmInfo.getKsouchiRid();
    }

    /**
     * <p>[概 要] 監視装置履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ksouchiRid 監視装置履歴ＩＤ
     */
    public final void setKsouchiRid(KsouchiRid ksouchiRid) {
        this.commonAlarmInfo.setKsouchiRid(ksouchiRid);
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sitenCd ブロック支店ＣＤ
     */
    public final SitenCd getSitenCd() {
        return commonAlarmInfo.getSitenCd();
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sitenCd ブロック支店ＣＤ
     */
    public final void setSitenCd(SitenCd sitenCd) {
        this.commonAlarmInfo.setSitenCd(sitenCd);
    }

    /**
     * <p>[概 要] ブロック支店履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sitenRid ブロック支店履歴ＩＤ
     */
    public final SitenRid getSitenRid() {
        return commonAlarmInfo.getSitenRid();
    }

    /**
     * <p>[概 要] ブロック支店履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sitenRid ブロック支店履歴ＩＤ
     */
    public final void setSitenRid(SitenRid sitenRid) {
        this.commonAlarmInfo.setSitenRid(sitenRid);
    }

    /**
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return eigyoCd 県域支店ＣＤ
     */
    public final EigyoCd getEigyoCd() {
        return commonAlarmInfo.getEigyoCd();
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param eigyoCd 県域支店ＣＤ
     */
    public final void setEigyoCd(EigyoCd eigyoCd) {
        this.commonAlarmInfo.setEigyoCd(eigyoCd);
    }

    /**
     * <p>[概 要] 県域支店履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return eigyoRid 県域支店履歴ＩＤ
     */
    public final EigyoRid getEigyoRid() {
        return commonAlarmInfo.getEigyoRid();
    }

    /**
     * <p>[概 要] 県域支店履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param eigyoRid 県域支店履歴ＩＤ
     */
    public final void setEigyoRid(EigyoRid eigyoRid) {
        this.commonAlarmInfo.setEigyoRid(eigyoRid);
    }

    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return scCd サービスセンタＣＤ
     */
    public final ScCd getScCd() {
        return commonAlarmInfo.getScCd();
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param scCd サービスセンタＣＤ
     */
    public final void setScCd(ScCd scCd) {
        this.commonAlarmInfo.setScCd(scCd);
    }

    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return scRid サービスセンタ履歴ＩＤ
     */
    public final ScRid getScRid() {
        return commonAlarmInfo.getScRid();
    }

    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param scRid サービスセンタ履歴ＩＤ
     */
    public final void setScRid(ScRid scRid) {
        this.commonAlarmInfo.setScRid(scRid);
    }

    /**
     * <p>[概 要] 設置フロアＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return floorCd 設置フロアＣＤ
     */
    public final FloorCd getFloorCd() {
        return commonAlarmInfo.getFloorCd();
    }

    /**
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param floorCd 設置フロアＣＤ
     */
    public final void setFloorCd(FloorCd floorCd) {
        this.commonAlarmInfo.setFloorCd(floorCd);
    }

    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return floorNm 設置フロア名称
     */
    public final FloorNm getFloorNm() {
        return commonAlarmInfo.getFloorNm();
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param floorNm 設置フロア名称
     */
    public final void setFloorNm(FloorNm floorNm) {
        this.commonAlarmInfo.setFloorNm(floorNm);
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sisnkaiSoCd 資産管理会社ＣＤ（装置）
     */
    public final SisnkaiCd getSisnkaiSoCd() {
        return commonAlarmInfo.getSisnkaiSoCd();
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sisnkaiSoCd 資産管理会社ＣＤ（装置）
     */
    public final void setSisnkaiSoCd(SisnkaiCd sisnkaiSoCd) {
        this.commonAlarmInfo.setSisnkaiSoCd(sisnkaiSoCd);
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sisnkaiSoRid 資産管理会社履歴ＩＤ（装置）
     */
    public final SisnkaiRid getSisnkaiSoRid() {
        return commonAlarmInfo.getSisnkaiSoRid();
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sisnkaiSoRid 資産管理会社履歴ＩＤ（装置）
     */
    public final void setSisnkaiSoRid(SisnkaiRid sisnkaiSoRid) {
        this.commonAlarmInfo.setSisnkaiSoRid(sisnkaiSoRid);
    }

    /**
     * <p>[概 要] 資産管理事業本部ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sisnjghbCd 資産管理事業本部ＣＤ
     */
    public final SisnjghbCd getSisnjghbCd() {
        return commonAlarmInfo.getSisnjghbCd();
    }

    /**
     * <p>[概 要] 資産管理事業本部ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sisnjghbCd 資産管理事業本部ＣＤ
     */
    public final void setSisnjghbCd(SisnjghbCd sisnjghbCd) {
        this.commonAlarmInfo.setSisnjghbCd(sisnjghbCd);
    }

    /**
     * <p>[概 要] 資産管理事業部ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sisnjgbuCd 資産管理事業部
     */
    public final SisnjgbuCd getSisnjgbuCd() {
        return commonAlarmInfo.getSisnjgbuCd();
    }

    /**
     * <p>[概 要] 資産管理事業部ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sisnjgbuCd 資産管理事業部ＣＤ
     */
    public final void setSisnjgbuCd(SisnjgbuCd sisnjgbuCd) {
        this.commonAlarmInfo.setSisnjgbuCd(sisnjgbuCd);
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sisnjgshCd 資産管理事業所ＣＤ
     */
    public final SisnjgshCd getSisnjgshCd() {
        return commonAlarmInfo.getSisnjgshCd();
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sisnjgshCd 資産管理事業所ＣＤ
     */
    public final void setSisnjgshCd(SisnjgshCd sisnjgshCd) {
        this.commonAlarmInfo.setSisnjgshCd(sisnjgshCd);
    }

    /**
     * <p>[概 要] 資産管理事業所履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sisnjgshRid 資産管理事業所履歴ＩＤ
     */
    public final SisnjgshRid getSisnjgshRid() {
        return commonAlarmInfo.getSisnjgshRid();
    }

    /**
     * <p>[概 要] 資産管理事業所履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sisnjgshRid 資産管理事業所履歴ＩＤ
     */
    public final void setSisnjgshRid(SisnjgshRid sisnjgshRid) {
        this.commonAlarmInfo.setSisnjgshRid(sisnjgshRid);
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sinsetuFlg 新設中試験モードフラグ
     */
    public final SinsetuFlg getSinsetuFlg() {
        return commonAlarmInfo.getSinsetuFlg();
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sinsetuFlg 新設中試験モードフラグ
     */
    public final void setSinsetuFlg(SinsetuFlg sinsetuFlg) {
        this.commonAlarmInfo.setSinsetuFlg(sinsetuFlg);
    }

    /**
     * <p>[概 要] ユニット数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return unitSu ユニット数
     */
    public final UnitSu getUnitSu() {
        return commonAlarmInfo.getUnitSu();
    }

    /**
     * <p>[概 要] ユニット数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param unitSu ユニット数
     */
    public final void setUnitSu(UnitSu unitSu) {
        this.commonAlarmInfo.setUnitSu(unitSu);
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("commonAlarmInfo = ");
        sb.append(commonAlarmInfo);

        return sb.toString();

    }

}

/*
 * $Log: AbstractAlarmInfoGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
