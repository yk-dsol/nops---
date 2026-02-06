package jp.co.ntt_f.ops.message.eis.node.group;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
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
 * <p>[概 要] 共通警報情報グループを表現します。</p>
 * <p>[詳 細] 警報分析機能で共通で扱う電文項目オブジェクトの集約です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class CommonAlarmInfoGroup extends AbstractCompositeItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommonAlarmInfoGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 電文種別です。
     */
    private MsgKind msgKind = MsgKind.NULL;

    /**
     * 発生・復旧フラグです。
     */
    private HeHuFlg heHuFlg = HeHuFlg.NULL;

    /**
     * 警報内容ＣＤです。
     */
    private KeihouCd keihouCd = KeihouCd.NULL;

    /**
     * 警報内容名称です。
     */
    private KeihouNm keihouNm = KeihouNm.NULL;

    /**
     * 警報種別ＣＤです。
     */
    private KeihouSbtCd keihouSbtCd = KeihouSbtCd.NULL;

    /**
     * 警報種別名称です。
     */
    private KeihouSbtNm keihouSbtNm = KeihouSbtNm.NULL;

    /**
     * 警報識別ＣＤです。
     */
    private KeihoSibtCd keihoSibtCd = KeihoSibtCd.NULL;

    /**
     * 警報日時識別です。
     */
    private KeihodtSbt keihodtSbt = KeihodtSbt.NULL;

    /**
     * 警報識別詳細ＣＤです。
     */
    private KeihoSistCd keihoSistCd = KeihoSistCd.NULL;

    /**
     * 地気端子種別ＣＤです。
     */
    private TikitansiSbtCd tikitansiSbtCd = TikitansiSbtCd.NULL;

    /**
     * 対応分類ＣＤです。
     */
    private TaioubunruiCd taioubunruiCd = TaioubunruiCd.NULL;

    /**
     * 対応分類名称です。
     */
    private TaioubunruiNm taioubunruiNm = TaioubunruiNm.NULL;

    /**
     * 停電マスクフラグです。
     */
    private TidenMskFlg tidenMskFlg = TidenMskFlg.NULL;

    /**
     * 警報マスクフラグです。
     */
    private KeihoMskFlg keihoMskFlg = KeihoMskFlg.NULL;

    /**
     * 自動配信対象フラグです。
     */
    private AutoDevFlg autoDevFlg = AutoDevFlg.NONTARGET;

    /**
     * 自動対応管理フラグです。
     */
    private AutoTaioFlg autoTaioFlg = AutoTaioFlg.NON_CORRESPOND;

    /**
     * Ｍ系・簡易ＲＥ識別フラグです。
     */
    private MbFlg mbFlg = MbFlg.NULL;

    /**
     * 情報転送装置ＩＤです。
     */
    private XferId xferId = XferId.NULL;

    /**
     * ビルＩＤです。
     */
    private BillId billId = BillId.NULL;

    /**
     * ビル履歴ＩＤです。
     */
    private BillRid billRid = BillRid.NULL;

    /**
     * ビルランクＣＤです。
     */
    private BlrankCd blrankCd = BlrankCd.NULL;

    /**
     * 資産管理会社履歴ＩＤ(ビル)です。
     */
    private SisnkaiRid sisnkaiBkRid = SisnkaiRid.NULL;

    /**
     * 監視装置ＩＤです。
     */
    private SotiId sotiId = SotiId.NULL;

    /**
     * 監視装置履歴ＩＤです。
     */
    private KsouchiRid ksouchiRid = KsouchiRid.NULL;

    /**
     * ブロック支店ＣＤです。
     */
    private SitenCd sitenCd = SitenCd.NULL;

    /**
     * ブロック支店履歴ＩＤです。
     */
    private SitenRid sitenRid = SitenRid.NULL;

    /**
     * 県域支店ＣＤです。
     */
    private EigyoCd eigyoCd = EigyoCd.NULL;

    /**
     * 県域支店履歴ＩＤです。
     */
    private EigyoRid eigyoRid = EigyoRid.NULL;

    /**
     * サービスセンタＣＤです。
     */
    private ScCd scCd = ScCd.NULL;

    /**
     * サービスセンタ履歴ＩＤです。
     */
    private ScRid scRid = ScRid.NULL;

    /**
     * 設置フロアＣＤです。
     */
    private FloorCd floorCd = FloorCd.NULL;

    /**
     * 設置フロア名称です。
     */
    private FloorNm floorNm = FloorNm.NULL;

    /**
     * 資産管理会社ＣＤ（装置）です。
     */
    private SisnkaiCd sisnkaiSoCd = SisnkaiCd.NULL;

    /**
     * 資産管理会社履歴ＩＤ（装置）です。
     */
    private SisnkaiRid sisnkaiSoRid = SisnkaiRid.NULL;

    /**
     * 資産管理事業本部ＣＤです。
     */
    private SisnjghbCd sisnjghbCd = SisnjghbCd.NULL;

    /**
     * 資産管理事業部ＣＤです。
     */
    private SisnjgbuCd sisnjgbuCd = SisnjgbuCd.NULL;

    /**
     * 資産管理事業所ＣＤです。
     */
    private SisnjgshCd sisnjgshCd = SisnjgshCd.NULL;

    /**
     * 資産管理会社事業所履歴ＩＤです。
     */
    private SisnjgshRid sisnjgshRid = SisnjgshRid.NULL;

    /**
     * 新設中試験モードフラグです。
     */
    private SinsetuFlg sinsetuFlg = SinsetuFlg.NULL;

    /**
     * ユニット数です。
     */
    private UnitSu unitSu = UnitSu.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CommonAlarmInfoGroup() {
        super();
    }

    /**
     * <p>[概 要] 電文種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return msgKind 電文種別
     */
    public MsgKind getMsgKind() {
        return msgKind;
    }

    /**
     * <p>[概 要] 電文種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMsgKind 電文種別
     */
    public void setMsgKind(MsgKind newMsgKind) {
        this.msgKind = newMsgKind;
    }

    /**
     * <p>[概 要] 発生・復旧フラグ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生・復旧フラグ
     */
    public HeHuFlg getHeHuFlg() {
        return heHuFlg;
    }

    /**
     * <p>[概 要] 発生・復旧フラグ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHeHuFlg 発生・復旧フラグ
     */
    public void setHeHuFlg(HeHuFlg newHeHuFlg) {
        this.heHuFlg = newHeHuFlg;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihouCd 警報内容ＣＤ
     */
    public KeihouCd getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 警報内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容ＣＤ
     */
    public void setKeihouCd(KeihouCd newKeihouCd) {
        this.keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihouNm 警報内容名称
     */
    public KeihouNm getKeihouNm() {
        return keihouNm;
    }

    /**
     * <p>[概 要] 警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouNm 警報内容名称
     */
    public void setKeihouNm(KeihouNm newKeihouNm) {
        this.keihouNm = newKeihouNm;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihouSbtCd 警報種別ＣＤ
     */
    public KeihouSbtCd getKeihouSbtCd() {
        return keihouSbtCd;
    }

    /**
     * <p>[概 要] 警報種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouSbtCd 警報種別ＣＤ
     */
    public void setKeihouSbtCd(KeihouSbtCd newKeihouSbtCd) {
        this.keihouSbtCd = newKeihouSbtCd;
    }

    /**
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihouSbtNm 警報種別名称
     */
    public KeihouSbtNm getKeihouSbtNm() {
        return keihouSbtNm;
    }

    /**
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouSbtNm 警報種別名称
     */
    public void setKeihouSbtNm(KeihouSbtNm newKeihouSbtNm) {
        this.keihouSbtNm = newKeihouSbtNm;
    }

    /**
     * <p>[概 要] 警報識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihoSibtCd 警報識別ＣＤ
     */
    public KeihoSibtCd getKeihoSibtCd() {
        return keihoSibtCd;
    }

    /**
     * <p>[概 要] 警報識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 警報識別ＣＤ
     */
    public void setKeihoSibtCd(KeihoSibtCd newKeihoSibtCd) {
        this.keihoSibtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] 警報日時識別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihodtSbt 警報日時識別
     */
    public KeihodtSbt getKeihodtSbt() {
        return keihodtSbt;
    }

    /**
     * <p>[概 要] 警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihodtSbt 警報日時識別
     */
    public void setKeihodtSbt(KeihodtSbt newKeihodtSbt) {
        this.keihodtSbt = newKeihodtSbt;
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihoSistCd 警報識別詳細ＣＤ
     */
    public KeihoSistCd getKeihoSistCd() {
        return keihoSistCd;
    }

    /**
     * <p>[概 要] 警報識別詳細ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSistCd 警報識別詳細ＣＤ
     */
    public void setKeihoSistCd(KeihoSistCd newKeihoSistCd) {
        this.keihoSistCd = newKeihoSistCd;
    }

    /**
     * <p>[概 要] 地気端子種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return tikitansiSbtCd 地気端子種別ＣＤ
     */
    public TikitansiSbtCd getTikitansiSbtCd() {
        return tikitansiSbtCd;
    }

    /**
     * <p>[概 要] 地気端子種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTikitansiSbtCd 地気端子種別ＣＤ
     */
    public void setTikitansiSbtCd(TikitansiSbtCd newTikitansiSbtCd) {
        this.tikitansiSbtCd = newTikitansiSbtCd;
    }

    /**
     * <p>[概 要] 対応分類ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return taioubunruiCd 対応分類ＣＤ
     */
    public TaioubunruiCd getTaioubunruiCd() {
        return taioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類ＣＤ
     */
    public void setTaioubunruiCd(TaioubunruiCd newTaioubunruiCd) {
        this.taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return taioubunruiNm 対応分類名称
     */
    public TaioubunruiNm getTaioubunruiNm() {
        return taioubunruiNm;
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNm 対応分類名称
     */
    public void setTaioubunruiNm(TaioubunruiNm newTaioubunruiNm) {
        this.taioubunruiNm = newTaioubunruiNm;
    }

    /**
     * <p>[概 要] 停電マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return tidenMskFlg 停電マスクフラグ
     */
    public TidenMskFlg getTidenMskFlg() {
        return tidenMskFlg;
    }

    /**
     * <p>[概 要] 停電マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenMskFlg 停電マスクフラグ
     */
    public void setTidenMskFlg(TidenMskFlg newTidenMskFlg) {
        this.tidenMskFlg = newTidenMskFlg;
    }

    /**
     * <p>[概 要] 警報マスクフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return keihoMskFlg 警報マスクフラグ
     */
    public KeihoMskFlg getKeihoMskFlg() {
        return keihoMskFlg;
    }

    /**
     * <p>[概 要] 警報マスクフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMskFlg 警報マスクフラグ
     */
    public void setKeihoMskFlg(KeihoMskFlg newKeihoMskFlg) {
        this.keihoMskFlg = newKeihoMskFlg;
    }

    /**
     * <p>[概 要] 自動配信対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動配信対象フラグ
     */
    public AutoDevFlg getAutoDevFlg() {
        return autoDevFlg;
    }

    /**
     * <p>[概 要] 自動配信対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAutoDevFlg 自動配信対象フラグ
     */
    public void setAutoDevFlg(AutoDevFlg newAutoDevFlg) {
        autoDevFlg = newAutoDevFlg;
    }

    /**
     * <p>[概 要] 自動対応管理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自動対応管理フラグ
     */
    public AutoTaioFlg getAutoTaioFlg() {
        return autoTaioFlg;
    }

    /**
     * <p>[概 要] 自動対応管理フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAutoTaioFlg 自動対応管理フラグ
     */
    public void setAutoTaioFlg(AutoTaioFlg newAutoTaioFlg) {
        autoTaioFlg = newAutoTaioFlg;
    }

    /**
     * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return mbFlg Ｍ系・簡易ＲＥ識別フラグ
     */
    public MbFlg getMbFlg() {
        return mbFlg;
    }

    /**
     * <p>[概 要] Ｍ系・簡易ＲＥ識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMbFlg Ｍ系・簡易ＲＥ識別フラグ
     */
    public void setMbFlg(MbFlg newMbFlg) {
        this.mbFlg = newMbFlg;
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return xferId 情報転送装置ＩＤ
     */
    public XferId getXferId() {
        return xferId;
    }

    /**
     * <p>[概 要] 情報転送装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newXferId 情報転送装置ＩＤ
     */
    public void setXferId(XferId newXferId) {
        this.xferId = newXferId;
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public BillId getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(BillId newBillId) {
        this.billId = newBillId;
    }

    /**
     * <p>[概 要] ビル履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return billRid ビル履歴ＩＤ
     */
    public BillRid getBillRid() {
        return billRid;
    }

    /**
     * <p>[概 要] ビル履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillRid ビル履歴ＩＤ
     */
    public void setBillRid(BillRid newBillRid) {
        this.billRid = newBillRid;
    }

    /**
     * <p>[概 要] ビルランクＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return blrankCd ビルランクＣＤ
     */
    public BlrankCd getBlrankCd() {
        return blrankCd;
    }

    /**
     * <p>[概 要] ビルランクＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankCd ビルランクＣＤ
     */
    public void setBlrankCd(BlrankCd newBlrankCd) {
        this.blrankCd = newBlrankCd;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（ビル）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sisnkaiBkRid 資産管理会社履歴ＩＤ（ビル）
     */
    public SisnkaiRid getSisnkaiBkRid() {
        return sisnkaiBkRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（ビル）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBkRid 資産管理会社履歴ＩＤ（ビル）
     */
    public void setSisnkaiBkRid(SisnkaiRid newSisnkaiBkRid) {
        this.sisnkaiBkRid = newSisnkaiBkRid;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sotiId 監視装置ＩＤ
     */
    public SotiId getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(SotiId newSotiId) {
        this.sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 監視装置履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ksouchiRid 監視装置履歴ＩＤ
     */
    public KsouchiRid getKsouchiRid() {
        return ksouchiRid;
    }

    /**
     * <p>[概 要] 監視装置履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKsouchiRid 監視装置履歴ＩＤ
     */
    public void setKsouchiRid(KsouchiRid newKsouchiRid) {
        this.ksouchiRid = newKsouchiRid;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sitenCd ブロック支店ＣＤ
     */
    public SitenCd getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店ＣＤ
     */
    public void setSitenCd(SitenCd newSitenCd) {
        this.sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] ブロック支店履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sitenRid ブロック支店履歴ＩＤ
     */
    public SitenRid getSitenRid() {
        return sitenRid;
    }

    /**
     * <p>[概 要] ブロック支店履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenRid ブロック支店履歴ＩＤ
     */
    public void setSitenRid(SitenRid newSitenRid) {
        this.sitenRid = newSitenRid;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return eigyoCd 県域支店ＣＤ
     */
    public EigyoCd getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店ＣＤ
     */
    public void setEigyoCd(EigyoCd newEigyoCd) {
        this.eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] 県域支店履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return eigyoRid 県域支店履歴ＩＤ
     */
    public EigyoRid getEigyoRid() {
        return eigyoRid;
    }

    /**
     * <p>[概 要] 県域支店履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoRid 県域支店履歴ＩＤ
     */
    public void setEigyoRid(EigyoRid newEigyoRid) {
        this.eigyoRid = newEigyoRid;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return scCd サービスセンタＣＤ
     */
    public ScCd getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタＣＤ
     */
    public void setScCd(ScCd newScCd) {
        this.scCd = newScCd;
    }

    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return scRid サービスセンタ履歴ＩＤ
     */
    public ScRid getScRid() {
        return scRid;
    }

    /**
     * <p>[概 要] サービスセンタ履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScRid サービスセンタ履歴ＩＤ
     */
    public void setScRid(ScRid newScRid) {
        this.scRid = newScRid;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return floorCd 設置フロアＣＤ
     */
    public FloorCd getFloorCd() {
        return floorCd;
    }

    /**
     * <p>[概 要] 設置フロアＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorCd 設置フロアＣＤ
     */
    public void setFloorCd(FloorCd newFloorCd) {
        this.floorCd = newFloorCd;
    }

    /**
     * <p>[概 要] 設置フロア名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return floorNm 設置フロア名称
     */
    public FloorNm getFloorNm() {
        return floorNm;
    }

    /**
     * <p>[概 要] 設置フロア名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFloorNm 設置フロア名称
     */
    public void setFloorNm(FloorNm newFloorNm) {
        this.floorNm = newFloorNm;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sisnkaiSoCd 資産管理会社ＣＤ
     */
    public SisnkaiCd getSisnkaiSoCd() {
        return sisnkaiSoCd;
    }

    /**
     * <p>[概 要] 資産管理会社ＣＤ（装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSoCd 資産管理会社ＣＤ（装置）
     */
    public void setSisnkaiSoCd(SisnkaiCd newSisnkaiSoCd) {
        this.sisnkaiSoCd = newSisnkaiSoCd;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（装置）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sisnkaiSoRid 資産管理会社履歴ＩＤ（装置）
     */
    public SisnkaiRid getSisnkaiSoRid() {
        return sisnkaiSoRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ＩＤ（装置）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiSoRid 資産管理会社履歴ＩＤ（装置）
     */
    public void setSisnkaiSoRid(SisnkaiRid newSisnkaiSoRid) {
        this.sisnkaiSoRid = newSisnkaiSoRid;
    }

    /**
     * <p>[概 要] 資産管理事業本部ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sisnjghbCd 資産管理事業本部ＣＤ
     */
    public SisnjghbCd getSisnjghbCd() {
        return sisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業本部ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjghbCd 資産管理事業本部ＣＤ
     */
    public void setSisnjghbCd(SisnjghbCd newSisnjghbCd) {
        this.sisnjghbCd = newSisnjghbCd;
    }

    /**
     * <p>[概 要] 資産管理事業部ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sisnjgbuCd 資産管理事業部
     */
    public SisnjgbuCd getSisnjgbuCd() {
        return sisnjgbuCd;
    }

    /**
     * <p>[概 要] 資産管理事業部ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgbuCd 資産管理事業部ＣＤ
     */
    public void setSisnjgbuCd(SisnjgbuCd newSisnjgbuCd) {
        this.sisnjgbuCd = newSisnjgbuCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sisnjgshCd 資産管理事業所ＣＤ
     */
    public SisnjgshCd getSisnjgshCd() {
        return sisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshCd 資産管理事業所ＣＤ
     */
    public void setSisnjgshCd(SisnjgshCd newSisnjgshCd) {
        this.sisnjgshCd = newSisnjgshCd;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sisnjgshRid 資産管理事業所履歴ＩＤ
     */
    public SisnjgshRid getSisnjgshRid() {
        return sisnjgshRid;
    }

    /**
     * <p>[概 要] 資産管理事業所履歴ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnjgshRid 資産管理事業所履歴ＩＤ
     */
    public void setSisnjgshRid(SisnjgshRid newSisnjgshRid) {
        this.sisnjgshRid = newSisnjgshRid;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sinsetuFlg 新設中試験モードフラグ
     */
    public SinsetuFlg getSinsetuFlg() {
        return sinsetuFlg;
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSinsetuFlg 新設中試験モードフラグ
     */
    public void setSinsetuFlg(SinsetuFlg newSinsetuFlg) {
        this.sinsetuFlg = newSinsetuFlg;
    }

    /**
     * <p>[概 要] ユニット数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return unitSu ユニット数
     */
    public UnitSu getUnitSu() {
        return unitSu;
    }

    /**
     * <p>[概 要] ユニット数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnitSu ユニット数
     */
    public void setUnitSu(UnitSu newUnitSu) {
        this.unitSu = newUnitSu;
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractCompositeItem newInstance() {
        return new CommonAlarmInfoGroup();
    }

    /**
     * <p>[概 要] この電文オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {
        return new IEisMessageItem[] {

                msgKind,
                heHuFlg,
                keihouCd,
                keihouNm,
                keihouSbtCd,
                keihouSbtNm,
                keihoSibtCd,
                keihodtSbt,
                keihoSistCd,
                tikitansiSbtCd,
                taioubunruiCd,
                taioubunruiNm,
                tidenMskFlg,
                keihoMskFlg,
                autoDevFlg,
                autoTaioFlg,
                mbFlg,
                xferId,
                billId,
                billRid,
                blrankCd,
                sisnkaiBkRid,
                sotiId,
                ksouchiRid,
                sitenCd,
                sitenRid,
                eigyoCd,
                eigyoRid,
                scCd,
                scRid,
                floorCd,
                floorNm,
                sisnkaiSoCd,
                sisnkaiSoRid,
                sisnjghbCd,
                sisnjgbuCd,
                sisnjgshCd,
                sisnjgshRid,
                sinsetuFlg,
                unitSu

        };
    }

    /**
     * <p>[概 要] フォーマット情報に従って生成された電文項目オブジェクトの参照を
     *            更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     */
    protected void updateItemReferences(IEisMessageItem[] items) {

        msgKind = (MsgKind) items[0];
        heHuFlg = (HeHuFlg) items[1];
        keihouCd = (KeihouCd) items[2];
        keihouNm = (KeihouNm) items[3];
        keihouSbtCd = (KeihouSbtCd) items[4];
        keihouSbtNm = (KeihouSbtNm) items[5];
        keihoSibtCd = (KeihoSibtCd) items[6];
        keihodtSbt = (KeihodtSbt) items[7];
        keihoSistCd = (KeihoSistCd) items[8];
        tikitansiSbtCd = (TikitansiSbtCd) items[9];
        taioubunruiCd = (TaioubunruiCd) items[10];
        taioubunruiNm = (TaioubunruiNm) items[11];
        tidenMskFlg = (TidenMskFlg) items[12];
        keihoMskFlg = (KeihoMskFlg) items[13];
        autoDevFlg = (AutoDevFlg) items[14];
        autoTaioFlg = (AutoTaioFlg) items[15];
        mbFlg = (MbFlg) items[16];
        xferId = (XferId) items[17];
        billId = (BillId) items[18];
        billRid = (BillRid) items[19];
        blrankCd = (BlrankCd) items[20];
        sisnkaiBkRid = (SisnkaiRid) items[21];
        sotiId = (SotiId) items[22];
        ksouchiRid = (KsouchiRid) items[23];
        sitenCd = (SitenCd) items[24];
        sitenRid = (SitenRid) items[25];
        eigyoCd = (EigyoCd) items[26];
        eigyoRid = (EigyoRid) items[27];
        scCd = (ScCd) items[28];
        scRid = (ScRid) items[29];
        floorCd = (FloorCd) items[30];
        floorNm = (FloorNm) items[31];
        sisnkaiSoCd = (SisnkaiCd) items[32];
        sisnkaiSoRid = (SisnkaiRid) items[33];
        sisnjghbCd = (SisnjghbCd) items[34];
        sisnjgbuCd = (SisnjgbuCd) items[35];
        sisnjgshCd = (SisnjgshCd) items[36];
        sisnjgshRid = (SisnjgshRid) items[37];
        sinsetuFlg = (SinsetuFlg) items[38];
        unitSu = (UnitSu) items[39];

    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{msgKind = ");
        sb.append(msgKind);
        sb.append(", heHuFlg = ");
        sb.append(heHuFlg);
        sb.append(", keihouCd = ");
        sb.append(keihouCd);
        sb.append(", keihouNm = ");
        sb.append(keihouNm);
        sb.append(", keihouSbtCd = ");
        sb.append(keihouSbtCd);
        sb.append(", keihouSbtNm = ");
        sb.append(keihouSbtNm);
        sb.append(", keihoSibtCd = ");
        sb.append(keihoSibtCd);
        sb.append(", keihodtSbt = ");
        sb.append(keihodtSbt);
        sb.append(", keihoSistCd = ");
        sb.append(keihoSistCd);
        sb.append(", tikitansiSbtCd = ");
        sb.append(tikitansiSbtCd);
        sb.append(", taioubunruiCd = ");
        sb.append(taioubunruiCd);
        sb.append(", taioubunruiNm = ");
        sb.append(taioubunruiNm);
        sb.append(", tidenMskFlg = ");
        sb.append(tidenMskFlg);
        sb.append(", keihoMskFlg = ");
        sb.append(keihoMskFlg);
        sb.append(", autoDevFlg = ");
        sb.append(autoDevFlg);
        sb.append(", autoTaioFlg = ");
        sb.append(autoTaioFlg);
        sb.append(", mbFlg = ");
        sb.append(mbFlg);
        sb.append(", xferId = ");
        sb.append(xferId);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", billRid = ");
        sb.append(billRid);
        sb.append(", blrankCd = ");
        sb.append(blrankCd);
        sb.append(", sisnkaiBkRid = ");
        sb.append(sisnkaiBkRid);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", ksouchiRid = ");
        sb.append(ksouchiRid);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", sitenRid = ");
        sb.append(sitenRid);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", eigyoRid = ");
        sb.append(eigyoRid);
        sb.append(", scCd = ");
        sb.append(scCd);
        sb.append(", scRid = ");
        sb.append(scRid);
        sb.append(", floorCd = ");
        sb.append(floorCd);
        sb.append(", floorNm = ");
        sb.append(floorNm);
        sb.append(", sisnkaiSoCd = ");
        sb.append(sisnkaiSoCd);
        sb.append(", sisnkaiSoRid = ");
        sb.append(sisnkaiSoRid);
        sb.append(", sisnjghbCd = ");
        sb.append(sisnjghbCd);
        sb.append(", sisnjgbuCd = ");
        sb.append(sisnjgbuCd);
        sb.append(", sisnjgshCd = ");
        sb.append(sisnjgshCd);
        sb.append(", sisnjgshRid = ");
        sb.append(sisnjgshRid);
        sb.append(", sinsetuFlg = ");
        sb.append(sinsetuFlg);
        sb.append(", unitSu = ");
        sb.append(unitSu);
        sb.append("}");

        return new String(sb);

    }

}

/*
 * $Log: CommonAlarmInfoGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

