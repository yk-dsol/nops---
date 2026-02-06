package jp.co.ntt_f.ops.message.eis.node.group;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.Keisoku;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuErrCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuId;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutaniCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutaniNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutansisbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.Kyokusei;
import jp.co.ntt_f.ops.message.eis.node.items.MacroFlg;
import jp.co.ntt_f.ops.message.eis.node.items.MbFlg;
import jp.co.ntt_f.ops.message.eis.node.items.SetteiJyotaisbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.SetteisbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.SikiValue;
import jp.co.ntt_f.ops.message.eis.node.items.SinsetuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.TidenMskFlg;

/**
 * <p>[概 要] 警報情報（計測）グループを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 共通警報情報以外の個別部の setter メソッドを定義しています。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class MeasAlarmInfoBO extends AbstractAlarmInfoGroup {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasAlarmInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストにマッピングする際のキーです
     */
    public static final String MESSAGE_KEY = "MeasAlarmInfoBO";

    /**
     * 計測ＩＤです。
     */
    private KeisokuId keisokuId = KeisokuId.NULL;

    /**
     * マクロ警報対象フラグです。
     */
    private MacroFlg macroFlg = MacroFlg.NON_TARGET;

    /**
     * 処理結果です。
     */
    private ProcResult procResult = ProcResult.NULL;

    /**
     * エラーコードです。
     */
    private ErrCd errCd = ErrCd.NULL;

    /**
     * センタ接続装置ＩＤです。
     */
    private CenterDivId centerDivId = CenterDivId.NULL;

    /**
     * 計測端子種別ＣＤです。
     */
    private KeisokutansisbtCd keisokutansisbtCd = KeisokutansisbtCd.NULL;

    /**
     * 計測単位ＣＤです。
     */
    private KeisokutaniCd keisokutaniCd = KeisokutaniCd.NULL;

    /**
     * 計測単位名称です。
     */
    private KeisokutaniNm keisokutaniNm = KeisokutaniNm.NULL;

    /**
     * 極性です。
     */
    private Kyokusei kyokusei = Kyokusei.NULL;

    /**
     * 計測値です。
     */
    private Keisoku keisoku = Keisoku.NULL;

    /**
     * 計測値エラーＣＤです。
     */
    private KeisokuErrCd keisokuErrCd = KeisokuErrCd.NULL;

    /**
     * 設定値識別ＣＤです。
     */
    private SetteisbtCd setteisbtCd = SetteisbtCd.NULL;

    /**
     * しきい値設定値です。
     */
    private SikiValue sikiValue = SikiValue.NULL;

    /**
     * 設定値状態識別ＣＤです。
     */
    private SetteiJyotaisbtCd setteiJyotaisbtCd = SetteiJyotaisbtCd.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 下記のフラグを初期化します。
     * <ol type="1">
     * <li>停電マスクフラグ ＝ "抑止対象外"</li>
     * <li>警報マスクフラグ ＝ "対象外"</li>
     * <li>Ｍ系・簡易ＲＥ識別フラグ ＝ "Ｍ系"</li>
     * <li>新設中試験モードフラグ ＝ "無し"</li>
     * </ol>
     */
    public MeasAlarmInfoBO() {
        super();
        // フラグ類の初期化
        setTidenMskFlg(TidenMskFlg.NONTARGET);
        setKeihoMskFlg(KeihoMskFlg.NONTARGET);
        setMbFlg(MbFlg.MKEI);
        setSinsetuFlg(SinsetuFlg.NOT_EXIST);
    }

    /**
     * <p>[概 要] センタ接続装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return センタ接続装置ＩＤ
     */
    public CenterDivId getCenterDivId() {
        return centerDivId;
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
     * <p>[概 要] 計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値
     */
    public Keisoku getKeisoku() {
        return keisoku;
    }

    /**
     * <p>[概 要] 計測値エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーコード
     */
    public KeisokuErrCd getKeisokuErrCd() {
        return keisokuErrCd;
    }

    /**
     * <p>[概 要] 計測ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測ＩＤ
     */
    public KeisokuId getKeisokuId() {
        return keisokuId;
    }

    /**
     * <p>[概 要] 計測単位ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位ＣＤ
     */
    public KeisokutaniCd getKeisokutaniCd() {
        return keisokutaniCd;
    }

    /**
     * <p>[概 要] 計測単位名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位名称
     */
    public KeisokutaniNm getKeisokutaniNm() {
        return keisokutaniNm;
    }

    /**
     * <p>[概 要] 計測端子種別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子種別ＣＤ
     */
    public KeisokutansisbtCd getKeisokutansisbtCd() {
        return keisokutansisbtCd;
    }
    /**
     * <p>[概 要] 極性を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 極性
     */
    public Kyokusei getKyokusei() {
        return kyokusei;
    }

    /**
     * <p>[概 要] マクロ対象フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロ対象フラグ
     */
    public MacroFlg getMacroFlg() {
        return macroFlg;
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
     * <p>[概 要] 設定値識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値識別ＣＤ
     */
    public SetteisbtCd getSetteisbtCd() {
        return setteisbtCd;
    }

    /**
     * <p>[概 要] しきい値設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return しきい値設定値
     */
    public SikiValue getSikiValue() {
        return sikiValue;
    }

    /**
     * <p>[概 要] 設定値状態識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定値状態識別ＣＤ
     */
    public SetteiJyotaisbtCd getSetteiJyotaisbtCd() {
        return setteiJyotaisbtCd;
    }

    /**
     * <p>[概 要] センタ接続装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCenterDivId センタ接続装置ＩＤ
     */
    public void setCenterDivId(CenterDivId newCenterDivId) {
        centerDivId = newCenterDivId;
    }

    /**
     * <p>[概 要] エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newErrCd エラーコード
     */
    public void setErrCd(ErrCd newErrCd) {
        errCd = newErrCd;
    }

    /**
     * <p>[概 要] 計測値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku 計測値
     */
    public void setKeisoku(Keisoku newKeisoku) {
        keisoku = newKeisoku;
    }

    /**
     * <p>[概 要] 計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd 計測値エラーコード
     */
    public void setKeisokuErrCd(KeisokuErrCd newKeisokuErrCd) {
        keisokuErrCd = newKeisokuErrCd;
    }

    /**
     * <p>[概 要] 計測ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuId 計測ＩＤ
     */
    public void setKeisokuId(KeisokuId newKeisokuId) {
        keisokuId = newKeisokuId;
    }

    /**
     * <p>[概 要] 計測単位ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniCd 計測単位ＣＤ
     */
    public void setKeisokutaniCd(KeisokutaniCd newKeisokutaniCd) {
        keisokutaniCd = newKeisokutaniCd;
    }

    /**
     * <p>[概 要] 計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniNm 計測単位名称
     */
    public void setKeisokutaniNm(KeisokutaniNm newKeisokutaniNm) {
        keisokutaniNm = newKeisokutaniNm;
    }

    /**
     * <p>[概 要] 計測端子種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutansisbtCd 計測端子種別ＣＤ
     */
    public void setKeisokutansisbtCd(KeisokutansisbtCd newKeisokutansisbtCd) {
        keisokutansisbtCd = newKeisokutansisbtCd;
    }

    /**
     * <p>[概 要] 極性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyokusei 極性
     */
    public void setKyokusei(Kyokusei newKyokusei) {
        kyokusei = newKyokusei;
    }

    /**
     * <p>[概 要] マクロ対象フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMacroFlg マクロ対象フラグ
     */
    public void setMacroFlg(MacroFlg newMacroFlg) {
        macroFlg = newMacroFlg;
    }

    /**
     * <p>[概 要] 処理結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newProcResult 処理結果
     */
    public void setProcResult(ProcResult newProcResult) {
        procResult = newProcResult;
    }

    /**
     * <p>[概 要] 設定値識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtCd 設定値識別ＣＤ
     */
    public void setSetteisbtCd(SetteisbtCd newSetteisbtCd) {
        setteisbtCd = newSetteisbtCd;
    }

    /**
     * <p>[概 要] しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikiValue しきい値設定値
     */
    public void setSikiValue(SikiValue newSikiValue) {
        sikiValue = newSikiValue;
    }

    /**
     * <p>[概 要] 設定値状態識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteiJyotaisbtCd 設定値状態識別ＣＤ
     */
    public void setSetteiJyotaisbtCd(SetteiJyotaisbtCd newSetteiJyotaisbtCd) {
        this.setteiJyotaisbtCd = newSetteiJyotaisbtCd;
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractCompositeItem newInstance() {
        return new MeasAlarmInfoBO();
    }

    /**
     * <p>[概 要] この電文オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {
        return new IEisMessageItem[] {
                commonAlarmInfo,
                keisokuId,
                macroFlg,
                procResult,
                errCd,
                centerDivId,
                keisokutansisbtCd,
                keisokutaniCd,
                keisokutaniNm,
                kyokusei,
                keisoku,
                keisokuErrCd,
                setteisbtCd,
                sikiValue,
                setteiJyotaisbtCd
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
        commonAlarmInfo     = (CommonAlarmInfoGroup) items[0];
        keisokuId           = (KeisokuId) items[1];
        macroFlg            = (MacroFlg) items[2];
        procResult          = (ProcResult) items[3];
        errCd               = (ErrCd) items[4];
        centerDivId         = (CenterDivId) items[5];
        keisokutansisbtCd   = (KeisokutansisbtCd) items[6];
        keisokutaniCd       = (KeisokutaniCd) items[7];
        keisokutaniNm       = (KeisokutaniNm) items[8];
        kyokusei            = (Kyokusei) items[9];
        keisoku             = (Keisoku) items[10];
        keisokuErrCd        = (KeisokuErrCd) items[11];
        setteisbtCd         = (SetteisbtCd) items[12];
        sikiValue           = (SikiValue) items[13];
        setteiJyotaisbtCd   = (SetteiJyotaisbtCd) items[14];
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{");
        sb.append(super.toString());
        sb.append(", keisokuId = ");
        sb.append(keisokuId);
        sb.append(", macroFlg = ");
        sb.append(macroFlg);
        sb.append(", procResult = ");
        sb.append(procResult);
        sb.append(", errCd = ");
        sb.append(errCd);
        sb.append(", centerDivId = ");
        sb.append(centerDivId);
        sb.append(", keisokutansisbtCd = ");
        sb.append(keisokutansisbtCd);
        sb.append(", keisokutaniCd = ");
        sb.append(keisokutaniCd);
        sb.append(", keisokutaniNm = ");
        sb.append(keisokutaniNm);
        sb.append(", kyokusei = ");
        sb.append(kyokusei);
        sb.append(", keisoku = ");
        sb.append(keisoku);
        sb.append(", keisokuErrCd = ");
        sb.append(keisokuErrCd);
        sb.append(", setteisbtCd = ");
        sb.append(setteisbtCd);
        sb.append(", sikiValue = ");
        sb.append(sikiValue);
        sb.append(", setteiJyotaisbtCd = ");
        sb.append(setteiJyotaisbtCd);
        sb.append("}");

        return sb.toString();

    }

}

/*
 * $Log: MeasAlarmInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
