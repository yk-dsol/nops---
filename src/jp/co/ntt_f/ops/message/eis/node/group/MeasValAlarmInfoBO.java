package jp.co.ntt_f.ops.message.eis.node.group;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.message.eis.node.items.Keisoku;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuErrCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutaniCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutaniNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutansisbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.Kyokusei;
import jp.co.ntt_f.ops.message.eis.node.items.SetteiJyotaisbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.SetteisbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.SikiValue;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;

/**
 * <p>[概 要] 警報情報（計測値）グループを表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class MeasValAlarmInfoBO extends AbstractCompositeItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasValAlarmInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測内容ＣＤです。
     */
    private KeisokuCd keisokuCd = KeisokuCd.NULL;

    /**
     * 計測内容名称です。
     */
    private KeisokuNm keisokuNm = KeisokuNm.NULL;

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
     * 監視装置ＩＤ（計測値）です。
     */
    private SotiId sotiIdKeisoku = SotiId.NULL;

    /**
     * 設定値状態識別ＣＤです。
     */
    private SetteiJyotaisbtCd setteiJyotaisbtCd = SetteiJyotaisbtCd.NULL;

    /**
     * Null オブジェクトです。
     */
    public static final MeasValAlarmInfoBO NULL = new MeasValAlarmInfoBO();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 下記のオブジェクトを初期化します。
     * <ol type="1">
     * <li>設定値識別ＣＤ ＝ "値なし"</li>
     * <li>設定値状態識別ＣＤ ＝ "通常"</li>
     * </ol>
     */
    public MeasValAlarmInfoBO() {
        super();
        this.setteisbtCd = SetteisbtCd.NON_VAL;
        this.setteiJyotaisbtCd = SetteiJyotaisbtCd.NOMAL;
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
     * <p>[概 要] 計測値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisoku 計測値
     */
    public void setKeisoku(Keisoku newKeisoku) {
        this.keisoku = newKeisoku;
    }

    /**
     * <p>[概 要] 計測内容ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容ＣＤ
     */
    public KeisokuCd getKeisokuCd() {
        return keisokuCd;
    }

    /**
     * <p>[概 要] 計測内容ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuCd 計測内容ＣＤ
     */
    public void setKeisokuCd(KeisokuCd newKeisokuCd) {
        this.keisokuCd = newKeisokuCd;
    }

    /**
     * <p>[概 要] 計測値エラーＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測値エラーＣＤ
     */
    public KeisokuErrCd getKeisokuErrCd() {
        return keisokuErrCd;
    }

    /**
     * <p>[概 要] 計測値エラーＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd 計測値エラーＣＤ
     */
    public void setKeisokuErrCd(KeisokuErrCd newKeisokuErrCd) {
        this.keisokuErrCd = newKeisokuErrCd;
    }

    /**
     * <p>[概 要] 計測内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容名称
     */
    public KeisokuNm getKeisokuNm() {
        return keisokuNm;
    }

    /**
     * <p>[概 要] 計測内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuNm 計測内容名称
     */
    public void setKeisokuNm(KeisokuNm newKeisokuNm) {
        this.keisokuNm = newKeisokuNm;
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
     * <p>[概 要] 計測単位ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniCd 計測単位ＣＤ
     */
    public void setKeisokutaniCd(KeisokutaniCd newKeisokutaniCd) {
        this.keisokutaniCd = newKeisokutaniCd;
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
     * <p>[概 要] 計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniNm 計測単位名称
     */
    public void setKeisokutaniNm(KeisokutaniNm newKeisokutaniNm) {
        this.keisokutaniNm = newKeisokutaniNm;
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
     * <p>[概 要] 計測端子種別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutansisbtCd 計測端子種別ＣＤ
     */
    public void setKeisokutansisbtCd(KeisokutansisbtCd newKeisokutansisbtCd) {
        this.keisokutansisbtCd = newKeisokutansisbtCd;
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
     * <p>[概 要] 極性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKyokusei 極性
     */
    public void setKyokusei(Kyokusei newKyokusei) {
        this.kyokusei = newKyokusei;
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
     * <p>[概 要] 設定値識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetteisbtCd 設定値識別ＣＤ
     */
    public void setSetteisbtCd(SetteisbtCd newSetteisbtCd) {
        this.setteisbtCd = newSetteisbtCd;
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
     * <p>[概 要] しきい値設定値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikiValue しきい値設定値
     */
    public void setSikiValue(SikiValue newSikiValue) {
        this.sikiValue = newSikiValue;
    }

    /**
     * <p>[概 要] 監視装置ＩＤ（計測値）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return sotiIdKeisoku 監視装置ＩＤ（計測値）
     */
    public SotiId getSotiIdKeisoku() {
        return sotiIdKeisoku;
    }

    /**
     * <p>[概 要] 監視装置ＩＤ（計測値）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIdKeisoku 監視装置ＩＤ（計測値）
     */
    public void setSotiIdKeisoku(SotiId newSotiIdKeisoku) {
        this.sotiIdKeisoku = newSotiIdKeisoku;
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
        return new MeasValAlarmInfoBO();
    }

    /**
     * <p>[概 要] この電文オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {
        return new IEisMessageItem[] {
                keisokuCd,
                keisokuNm,
                keisokutansisbtCd,
                keisokutaniCd,
                keisokutaniNm,
                kyokusei,
                keisoku,
                keisokuErrCd,
                setteisbtCd,
                sikiValue,
                sotiIdKeisoku,
                setteiJyotaisbtCd
        };
    }

    /**
     * <p>[概 要] この電文オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items この電文オブジェクトのフォーマット情報
     */
    protected void updateItemReferences(IEisMessageItem[] items) {
        keisokuCd = (KeisokuCd) items[0];
        keisokuNm = (KeisokuNm) items[1];
        keisokutansisbtCd = (KeisokutansisbtCd) items[2];
        keisokutaniCd = (KeisokutaniCd) items[3];
        keisokutaniNm = (KeisokutaniNm) items[4];
        kyokusei = (Kyokusei) items[5];
        keisoku = (Keisoku) items[6];
        keisokuErrCd = (KeisokuErrCd) items[7];
        setteisbtCd = (SetteisbtCd) items[8];
        sikiValue = (SikiValue) items[9];
        sotiIdKeisoku = (SotiId) items[10];
        setteiJyotaisbtCd   = (SetteiJyotaisbtCd) items[11];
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
        sb.append("keisokuCd = ");
        sb.append(keisokuCd);
        sb.append(", keisokuNm = ");
        sb.append(keisokuNm);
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
        sb.append(", sotiIdKeisoku = ");
        sb.append(sotiIdKeisoku);
        sb.append(", setteiJyotaisbtCd = ");
        sb.append(setteiJyotaisbtCd);
        sb.append("}");

        return sb.toString();

    }

}

/*
 * $Log: MeasValAlarmInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
