package jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <P>[概 要] イベント履歴検索設定機能用計測情報BOです。</P>
 * <P>[詳 細] 特にありません。</P>
 * <P>[備 考] 特にありません。</P>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/01/23 v2_2-28 追加。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 柳 立川
 * @author 2007/01/23 松島 寿 v2_2-28 変更
 */
public class EventMeasValInfoGetBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventMeasValInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 計測内容名称です。
     */
    private String keisokuNm;

    /**
     * 計測値です。
     */
    private BigDecimal keisoku;

    /**
     * 計測単位名称です。
     */
    private String keisokutaniNm;

    /**
     * 極性です。
     */
    private String kyokusei;

    /**
     * 設定値識別名称です。
     */
    private String setteisbtNm;

    /**
     * 計測値エラーです。
     */
    private int keisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * しきい値設定値です。
     */
    private BigDecimal sikiValue;

    /**
     * 設定値識別CDです。
     */
    private int setteisbtCd = NullValueConstants.INT_NULL;

    // v2_2-28 追加開始
    /**
     * 設定値状態識別名称
     */
    private String setteiJyotaiSbtNm = null;

    /**
     * 設定値状態識別ＣＤ
     */
    private int setteiJyotaiSbtCd = NullValueConstants.INT_NULL;
    // v2_2-28 追加終了

    /**
     * <P>[概 要] コンストラクタです。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     */
    public EventMeasValInfoGetBO() {
        super();
    }

    /**
     * <P>[概 要] コピーコンストラクタです。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param requestMessage 対象の電文
     */
    public EventMeasValInfoGetBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <P>[概 要] 計測内容名称を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 計測内容名称
     */
    public String getKeisokuNm() {
        return keisokuNm;
    }

    /**
     * <P>[概 要] 計測内容名称を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newKeisokuNm 計測内容名称
     */
    public void setKeisokuNm(String newKeisokuNm) {
        keisokuNm = newKeisokuNm;
    }

    /**
     * <P>[概 要] 計測値を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 計測値
     */
    public BigDecimal getKeisoku() {
        return keisoku;
    }

    /**
     * <P>[概 要] 計測値を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newKeisoku 計測値
     */
    public void setKeisoku(BigDecimal newKeisoku) {
        keisoku = newKeisoku;
    }

    /**
     * <P>[概 要] 計測単位名称を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 計測単位名称
     */
    public String getKeisokutaniNm() {
        return keisokutaniNm;
    }

    /**
     * <P>[概 要] 計測単位名称を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newKeisokutaniNm 計測単位名称
     */
    public void setKeisokutaniNm(String newKeisokutaniNm) {
        keisokutaniNm = newKeisokutaniNm;
    }

    /**
     * <P>[概 要] 極性を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 極性
     */
    public String getKyokusei() {
        return kyokusei;
    }

    /**
     * <P>[概 要] 極性を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newKyokusei 極性
     */
    public void setKyokusei(String newKyokusei) {
        kyokusei = newKyokusei;
    }

    /**
     * <P>[概 要] 設定値識別名称を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 設定値識別名称
     */
    public String getSetteisbtNm() {
        return setteisbtNm;
    }

    /**
     * <P>[概 要] 設定値識別名称を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSetteisbtNm 設定値識別名称
     */
    public void setSetteisbtNm(String newSetteisbtNm) {
        setteisbtNm = newSetteisbtNm;
    }

    /**
     * <P>[概 要] 計測値エラーを返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 計測値エラー
     */
    public int getKeisokuErrCd() {
        return keisokuErrCd;
    }

    /**
     * <P>[概 要] 計測値エラーを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newKeisokuErrCd 計測値エラー
     */
    public void setKeisokuErrCd(int newKeisokuErrCd) {
        keisokuErrCd = newKeisokuErrCd;
    }

    /**
     * <P>[概 要] しきい値設定値を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return しきい値設定値
     */
    public BigDecimal getSikiValue() {
        return sikiValue;
    }

    /**
     * <P>[概 要] しきい値設定値を設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSikiValue しきい値設定値
     */
    public void setSikiValue(BigDecimal newSikiValue) {
        sikiValue = newSikiValue;
    }

    /**
     * <P>[概 要] 設定値識別CDを返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 設定値識別CD
     */
    public int getSetteisbtCd() {
        return setteisbtCd;
    }

    /**
     * <P>[概 要] 設定値識別CDを設定します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @param newSetteisbtCd 設定値識別CD
     */
    public void setSetteisbtCd(int newSetteisbtCd) {
        setteisbtCd = newSetteisbtCd;
    }

    // v2_2-28 追加開始
    /**
     * <P>[概 要] 設定値状態識別名称を返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 設定値状態識別名称
     */
    public String getSetteiJyotaiSbtNm() {
        return setteiJyotaiSbtNm;
    }

    /**
     * <p>[概 要] 設定値状態識別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-28 追加
     * @param newSetteiJyotaiSbtNm 設定値状態識別名称
     */
    public void setSetteiJyotaiSbtNm(String newSetteiJyotaiSbtNm) {
        setteiJyotaiSbtNm = newSetteiJyotaiSbtNm;
    }

    /**
     * <P>[概 要] 設定値状態識別CDを返します。</P>
     * <P>[詳 細] 特にありません。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 設定値状態識別CD
     */
    public int getSetteiJyotaiSbtCd() {
        return setteiJyotaiSbtCd;
    }

    /**
     * <p>[概 要] 設定値状態識別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-28 追加
     * @param newSetteiJyotaiSbtCd 設定状態識別CD
     */
    public void setSetteiJyotaiSbtCd(int newSetteiJyotaiSbtCd) {
        setteiJyotaiSbtCd = newSetteiJyotaiSbtCd;
    }
    // v2_2-28 追加終了

    /**
     * <P>[概 要] 本オブジェクトの文字列表現を返却します。</P>
     * <P>[詳 細] クラス内に設定されている情報をダンプします。</P>
     * <P>[備 考] 特にありません。</P>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", keisokuNm = ");
        sb.append(keisokuNm);
        sb.append(", keisoku = ");
        sb.append(keisoku);
        sb.append(", keisokutaniNm = ");
        sb.append(keisokutaniNm);
        sb.append(", kyokusei = ");
        sb.append(kyokusei);
        sb.append(", setteisbtNm = ");
        sb.append(setteisbtNm);
        sb.append(", keisokuErrCd = ");
        sb.append(keisokuErrCd);
        sb.append(", sikiValue = ");
        sb.append(sikiValue);
        // v2_2-28 追加開始
        sb.append(", setteiJyotaiSbtNm = ");
        sb.append(setteiJyotaiSbtNm);
        sb.append(", setteiJyotaiSbtCd = ");
        sb.append(setteiJyotaiSbtCd);
        // v2_2-28 追加終了

        return sb.toString();
    }
}

/*
 * $Log: EventMeasValInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
