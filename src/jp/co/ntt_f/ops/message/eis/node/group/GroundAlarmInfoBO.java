package jp.co.ntt_f.ops.message.eis.node.group;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.message.eis.common.items.ErrCd;
import jp.co.ntt_f.ops.message.eis.common.items.ProcResult;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.items.ChikiId;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.MacroFlg;
import jp.co.ntt_f.ops.message.eis.node.items.MbFlg;
import jp.co.ntt_f.ops.message.eis.node.items.SinsetuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.TidenMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.TmValue;

/**
 * <p>[概 要] 警報情報（地気）グループを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 共通警報情報以外の個別部の setter メソッドを定義しています。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
public final class GroundAlarmInfoBO extends AbstractAlarmInfoGroup {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GroundAlarmInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストにマッピングする際のキーです
     */
    public static final String MESSAGE_KEY = "GroundAlarmInfoBO";

    /**
     * 地気ＩＤです。
     */
    private ChikiId chikiId = ChikiId.NULL;

    /**
     * マクロ警報対象フラグです。
     */
    private MacroFlg macroFlg = MacroFlg.NON_TARGET;

    /**
     * 時間しきい値１設定値です。
     */
    private TmValue tmValue1 = TmValue.NULL;

    /**
     * 時間しきい値２設定値です。
     */
    private TmValue tmValue2 = TmValue.NULL;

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
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 下記のフラグを初期化します。
     * <ol type="1">
     * <li>停電マスクフラグ ＝ "抑止対象外"</li>
     * <li>警報マスクフラグ ＝ "対象外"</li>
     * <li>Ｍ系・簡易ＲＥ識別フラグ ＝ "Ｍ系"</li>
     * <li>新設中試験モードフラグ ＝ "無し"</li>
     * </ol>
     * </p>
     */
    public GroundAlarmInfoBO() {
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
     * <p>[概 要] 地気ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地気ＩＤ
     */
    public ChikiId getChikiId() {
        return chikiId;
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
     * <p>[概 要] 時間しきい値１設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値１設定値
     */
    public TmValue getTmValue1() {
        return tmValue1;
    }

    /**
     * <p>[概 要] 時間しきい値２設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間しきい値２設定値
     */
    public TmValue getTmValue2() {
        return tmValue2;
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
     * <p>[概 要] 地気ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChikiId 地気ＩＤ
     */
    public void setChikiId(ChikiId newChikiId) {
        chikiId = newChikiId;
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
     * <p>[概 要] 時間しきい値１設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTmValue1 時間しきい値１設定値
     */
    public void setTmValue1(TmValue newTmValue1) {
        tmValue1 = newTmValue1;
    }

    /**
     * <p>[概 要] 時間しきい値２設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTmValue2 時間しきい値２設定値
     */
    public void setTmValue2(TmValue newTmValue2) {
        tmValue2 = newTmValue2;
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractCompositeItem newInstance() {
        return new GroundAlarmInfoBO();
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

                chikiId,
                macroFlg,
                tmValue1,
                tmValue2,
                procResult,
                errCd,
                centerDivId,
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

        commonAlarmInfo = (CommonAlarmInfoGroup) items[0];

        chikiId = (ChikiId) items[1];
        macroFlg = (MacroFlg) items[2];
        tmValue1 = (TmValue) items[3];
        tmValue2 = (TmValue) items[4];
        procResult = (ProcResult) items[5];
        errCd = (ErrCd) items[6];
        centerDivId = (CenterDivId) items[7];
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
        sb.append(", chikiId = ");
        sb.append(chikiId);
        sb.append(", macroFlg = ");
        sb.append(macroFlg);
        sb.append(", tmValue1 = ");
        sb.append(tmValue1);
        sb.append(", tmValue2 = ");
        sb.append(tmValue2);
        sb.append(", procResult = ");
        sb.append(procResult);
        sb.append(", errCd = ");
        sb.append(errCd);
        sb.append(", centerDivId = ");
        sb.append(centerDivId);
        sb.append("}");

        return sb.toString();

    }

}

/*
 * $Log: GroundAlarmInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

