package jp.co.ntt_f.ops.message.eis.node.group;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoId;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtNm;
import jp.co.ntt_f.ops.message.eis.node.items.SitenCd;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;

/**
 * <p>[概 要] 監視SV送信用警報消込通知電文繰り返し部を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 陳 ろ
 */
public class ConfirmAlarmDetailGroup extends AbstractCompositeItem {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * Null オブジェクトです。
     */
    public static final ConfirmAlarmDetailGroup NULL
                                            = new ConfirmAlarmDetailGroup();

    /**
     * 発生警報ID
     */
    private KeihoId genId = KeihoId.NULL;

    /**
     * (発生または復旧)警報IDです。
     */
    private KeihoId alarmId = KeihoId.NULL;

    /**
     * 発生･復旧フラグです。
     */
    private HeHuFlg heHuFlg = HeHuFlg.NULL;

    /**
     * 警報種別名称です。
     */
    private KeihouSbtNm keihouSbtNm = KeihouSbtNm.NULL;

    /**
     * 監視装置IDです。
     */
    private SotiId sotiId = SotiId.NULL;

    /**
     * 発行者ブロック支店CDです。
     */
    private SitenCd sitenCd = SitenCd.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ConfirmAlarmDetailGroup() {
    }

    /**
     * <p>[概 要] 発生警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生警報ID
     */
    public KeihoId getGenId() {
        return genId;
    }

    /**
     * <p>[概 要] 発生警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenId 発生警報ID
     */
    public void setGenId(KeihoId newGenId) {
        genId = newGenId;
    }

    /**
     * <p>[概 要] (発生または復旧)警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return (発生または復旧)警報ID
     */
    public KeihoId getAlarmId() {
        return alarmId;
    }

    /**
     * <p>[概 要] (発生または復旧)警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmId (発生または復旧)警報ID
     */
    public void setAlarmId(KeihoId newAlarmId) {
        alarmId = newAlarmId;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return heHuFlg 発生・復旧フラグ
     */
    public HeHuFlg getHeHuFlg() {
        return heHuFlg;
    }

    /**
     * <p>[概 要] 発生・復旧フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 発生："1"、復旧："0"。</p>
     * @param newHeHuFlg 発生・復旧フラグ
     */
    public void setHeHuFlg(HeHuFlg newHeHuFlg) {
        heHuFlg = newHeHuFlg;
    }

    /**
     * <p>[概 要] 警報種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public KeihouSbtNm getKeihouSbtNm() {
        return keihouSbtNm;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouSbtNm 警報種別名称
     */
    public void setKeihouSbtNm(KeihouSbtNm newKeihouSbtNm) {
        keihouSbtNm = newKeihouSbtNm;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId  監視装置ID
     */
    public void setSotiId(SotiId newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public SotiId getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 発行者ブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発行者ブロック支店CD
     */
    public SitenCd getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] 発行者ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd 発行者ブロック支店CD
     */
    public void setSitenCd(SitenCd newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractCompositeItem newInstance() {
        return new ConfirmAlarmDetailGroup();
    }

    /**
     * <p>[概 要] この電文項目オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文項目オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {
        return new IEisMessageItem[] {
            genId,
            alarmId,
            heHuFlg,
            keihouSbtNm,
            sotiId,
            sitenCd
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
        genId = (KeihoId) items[0];
        alarmId = (KeihoId) items[1];
        heHuFlg = (HeHuFlg) items[2];
        keihouSbtNm = (KeihouSbtNm) items[3];
        sotiId = (SotiId) items[4];
        sitenCd = (SitenCd) items[5];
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
        sb.append("genId = ");
        sb.append(genId);
        sb.append(", alarmId = ");
        sb.append(alarmId);
        sb.append(", heHuFlg = ");
        sb.append(heHuFlg);
        sb.append(", keihouSbtNm = ");
        sb.append(keihouSbtNm);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append("}");

        return new String(sb);

    }
}

/*
 * $Log$
 */