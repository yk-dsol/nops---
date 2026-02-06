package jp.co.ntt_f.ops.mediation.common.bizcomponent.measinfogetchg;

import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractCompositeItem;
import jp.co.ntt_f.ops.message.eis.node.group.RegIntMeasExtrInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.items.Hosei;
import jp.co.ntt_f.ops.message.eis.node.items.Keisoku;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuErrCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutaniCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokutansisbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.Kyokusei;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 計測内容繰り返し部を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.3.1</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
public class MeasInfoGetChgReplyGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInfoGetChgReplyGroup.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Null オブジェクトです。
     */
    public static final MeasInfoGetChgReplyGroup NULL
                                            = new MeasInfoGetChgReplyGroup();
    /**
     * 監視装置 ID です。
     */
    private SotiId sotiId = SotiId.NULL;

    /**
     * 計測内容 CD です。
     */
    private KeisokuCd keisokuCd = KeisokuCd.NULL;

    /**
     * 計測単位 CD です。
     */
    private KeisokutaniCd keisokutaniCd = KeisokutaniCd.NULL;

    /**
     * 計測端子種別 CD です。
     */
    private KeisokutansisbtCd keisokutansisbtCd = KeisokutansisbtCd.NULL;

    /**
     * 計測値です。
     */
    private Keisoku keisoku = Keisoku.NULL;

    /**
     * 計測値エラーコードです。
     */
    private KeisokuErrCd keisokuErrCd = KeisokuErrCd.NULL;

    /**
     * 極性です。
     */
    private Hosei hosei = Hosei.NULL;

    /**
     * 極性です。
     */
    private Kyokusei kyokusei = Kyokusei.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasInfoGetChgReplyGroup() {
    }

    /**
     * <p>[概 要] 監視装置 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置 ID
     */
    public SotiId getSotiId() {
        return sotiId;
    }
    /**
     * <p>[概 要] 監視装置 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置 ID
     */
    public void setSotiId(SotiId newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 計測内容 CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測内容 CD
     */
    public KeisokuCd getKeisokuCd() {
        return keisokuCd;
    }

    /**
     * <p>[概 要] 計測内容 CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuCd 計測内容 CD
     */
    public void setKeisokuCd(KeisokuCd newKeisokuCd) {
        keisokuCd = newKeisokuCd;
    }

    /**
     * <p>[概 要] 計測単位 CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測単位 CD
     */
    public KeisokutaniCd getKeisokutaniCd() {
        return keisokutaniCd;
    }

    /**
     * <p>[概 要] 計測単位 CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutaniCd 計測単位 CD
     */
    public void setKeisokutaniCd(KeisokutaniCd newKeisokutaniCd) {
        keisokutaniCd = newKeisokutaniCd;
    }

    /**
     * <p>[概 要] 計測端子種別 CD を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子種別 CD
     */
    public KeisokutansisbtCd getKeisokutansisbtCd() {
        return keisokutansisbtCd;
    }

    /**
     * <p>[概 要] 計測端子種別 CD を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokutansisbtCd 計測端子種別 CD
     */
    public void setKeisokutansisbtCd(KeisokutansisbtCd newKeisokutansisbtCd) {
        keisokutansisbtCd = newKeisokutansisbtCd;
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
        keisoku = newKeisoku;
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
     * <p>[概 要] 計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuErrCd 計測値エラーコード
     */
    public void setKeisokuErrCd(KeisokuErrCd newKeisokuErrCd) {
        keisokuErrCd = newKeisokuErrCd;
    }

    /**
     * <p>[概 要] 補正値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 補正値
     */
    public Hosei getHosei() {
        return hosei;
    }

    /**
     * <p>[概 要] 補正値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHosei 補正値
     */
    public void setHosei(Hosei newHosei) {
        hosei = newHosei;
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
        kyokusei = newKyokusei;
    }

    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    protected AbstractCompositeItem newInstance() {
        return new RegIntMeasExtrInfoGroup();
    }

    /**
     * <p>[概 要] この電文項目オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文項目オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {
        return new IEisMessageItem[] {
             sotiId,
             keisokuCd,
             keisokutaniCd,
             keisokutansisbtCd,
             keisoku,
             keisokuErrCd,
             hosei,
             kyokusei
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

        sotiId = (SotiId)items[0];
        keisokuCd = (KeisokuCd)items[1];
        keisokutaniCd = (KeisokutaniCd)items[2];
        keisokutansisbtCd = (KeisokutansisbtCd)items[3];
        keisoku = (Keisoku)items[4];
        keisokuErrCd = (KeisokuErrCd)items[5];
        hosei = (Hosei)items[6];
        kyokusei = (Kyokusei)items[7];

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
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", keisokuCd = ");
        sb.append(keisokuCd);
        sb.append(", keisokutaniCd = ");
        sb.append(keisokutaniCd);
        sb.append(", keisokutansisbtCd = ");
        sb.append(keisokutansisbtCd);
        sb.append(", keisoku = ");
        sb.append(keisoku);
        sb.append(", keisokuErrCd = ");
        sb.append(keisokuErrCd);
        sb.append(", kyokusei = ");
        sb.append(kyokusei);
        sb.append(", hosei = ");
        sb.append(hosei);
        sb.append("}");

        return new String(sb);
    }
}

/*
 * $Log: MeasInfoGetChgReplyGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
