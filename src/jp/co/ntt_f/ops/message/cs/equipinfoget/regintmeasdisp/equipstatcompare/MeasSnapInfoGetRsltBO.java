package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 計測スナップ情報取得結果格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public final class MeasSnapInfoGetRsltBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasSnapInfoGetRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 比較元･計測内容CDです。
     */
    private int motKeisokuCd = NullValueConstants.INT_NULL;

    /**
     * 比較元･計測内容名称です。
     */
    private String motKeisokuNm;

    /**
     * 比較元･計測端子種別CDです。
     */
    private int motKeisokutansisbtCd = NullValueConstants.INT_NULL;

    /**
     * 比較元･計測単位CDです。
     */
    private int motKeisokutaniCd = NullValueConstants.INT_NULL;

    /**
     * 比較元･計測単位名称です。
     */
    private String motKeisokutaniNm;

    /**
     * 比較元･極性です。
     */
    private String motKyokusei;

    /**
     * 比較元･計測値です。
     */
    private BigDecimal motKeisoku;

    /**
     * 比較元･計測値エラーコードです。
     */
    private int motKeisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * 比較元･計測値エラー名称です。
     */
    private String motKeisokuErrNm;

    /**
     * 比較先･計測内容CDです。
     */
    private int sakKeisokuCd = NullValueConstants.INT_NULL;

    /**
     * 比較先･計測内容名称です。
     */
    private String sakKeisokuNm;

    /**
     * 比較先･計測端子種別CDです。
     */
    private int sakKeisokutansisbtCd = NullValueConstants.INT_NULL;

    /**
     * 比較先･計測単位CDです。
     */
    private int sakKeisokutaniCd = NullValueConstants.INT_NULL;

    /**
     * 比較先･計測単位名称です。
     */
    private String sakKeisokutaniNm;

    /**
     * 比較先･極性です。
     */
    private String sakKyokusei;

    /**
     * 比較先･計測値です。
     */
    private BigDecimal sakKeisoku;

    /**
     * 比較先･計測値エラーコードです。
     */
    private int sakKeisokuErrCd = NullValueConstants.INT_NULL;

    /**
     * 比較先･計測値エラー名称です。
     */
    private String sakKeisokuErrNm;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasSnapInfoGetRsltBO() {

    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 比較元･計測内容CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･計測内容CD
     */
    public int getMotKeisokuCd() {
        return motKeisokuCd;
    }

    /**
     * <p>[概 要] 比較元･計測内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeisokuCd 比較元･計測内容CD
     */
    public void setMotKeisokuCd(int newMotKeisokuCd) {
        motKeisokuCd = newMotKeisokuCd;
    }

    /**
     * <p>[概 要] 比較元･計測内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･計測内容名称
     */
    public String getMotKeisokuNm() {
        return motKeisokuNm;
    }

    /**
     * <p>[概 要] 比較元･計測内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeisokuNm 比較元･計測内容名称
     */
    public void setMotKeisokuNm(String newMotKeisokuNm) {
        motKeisokuNm = newMotKeisokuNm;
    }

    /**
     * <p>[概 要] 比較元･計測端子種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･計測端子種別CD
     */
    public int getMotKeisokutansisbtCd() {
        return motKeisokutansisbtCd;
    }

    /**
     * <p>[概 要] 比較元･計測端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeisokutansisbtCd 比較元･計測端子種別CD
     */
    public void setMotKeisokutansisbtCd(int newMotKeisokutansisbtCd) {
        motKeisokutansisbtCd = newMotKeisokutansisbtCd;
    }

    /**
     * <p>[概 要] 比較元･計測単位CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･計測単位CD
     */
    public int getMotKeisokutaniCd() {
        return motKeisokutaniCd;
    }

    /**
     * <p>[概 要] 比較元･計測単位CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeisokutaniCd 比較元･計測単位CD
     */
    public void setMotKeisokutaniCd(int newMotKeisokutaniCd) {
        motKeisokutaniCd = newMotKeisokutaniCd;
    }

    /**
     * <p>[概 要] 比較元･計測単位名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･計測単位名称
     */
    public String getMotKeisokutaniNm() {
        return motKeisokutaniNm;
    }

    /**
     * <p>[概 要] 比較元･計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeisokutaniNm 比較元･計測単位名称
     */
    public void setMotKeisokutaniNm(String newMotKeisokutaniNm) {
        motKeisokutaniNm = newMotKeisokutaniNm;
    }

    /**
     * <p>[概 要] 比較元･極性を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･極性
     */
    public String getMotKyokusei() {
        return motKyokusei;
    }

    /**
     * <p>[概 要] 比較元･極性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKyokusei 比較元･極性
     */
    public void setMotKyokusei(String newMotKyokusei) {
        motKyokusei = newMotKyokusei;
    }

    /**
     * <p>[概 要] 比較元･計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･計測値
     */
    public BigDecimal getMotKeisoku() {
        return motKeisoku;
    }

    /**
     * <p>[概 要] 比較元･計測値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeisoku 比較元･計測値
     */
    public void setMotKeisoku(BigDecimal newMotKeisoku) {
        motKeisoku = newMotKeisoku;
    }

    /**
     * <p>[概 要] 比較元･計測値エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･計測値エラーコード
     */
    public int getMotKeisokuErrCd() {
        return motKeisokuErrCd;
    }

    /**
     * <p>[概 要] 比較元･計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeisokuErrCd 比較元･計測値エラーコード
     */
    public void setMotKeisokuErrCd(int newMotKeisokuErrCd) {
        motKeisokuErrCd = newMotKeisokuErrCd;
    }

    /**
     * <p>[概 要] 比較元･計測値エラー名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較元･計測値エラー名称
     */
    public String getMotKeisokuErrNm() {
        return motKeisokuErrNm;
    }

    /**
     * <p>[概 要] 比較元･計測値エラー名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMotKeisokuErrNm 比較元･計測値エラー名称
     */
    public void setMotKeisokuErrNm(String newMotKeisokuErrNm) {
        motKeisokuErrNm = newMotKeisokuErrNm;
    }

    /**
     * <p>[概 要] 比較先･計測内容CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･計測内容CD
     */
    public int getSakKeisokuCd() {
        return sakKeisokuCd;
    }

    /**
     * <p>[概 要] 比較先･計測内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeisokuCd 比較先･計測内容CD
     */
    public void setSakKeisokuCd(int newSakKeisokuCd) {
        sakKeisokuCd = newSakKeisokuCd;
    }

    /**
     * <p>[概 要] 比較先･計測内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･計測内容名称
     */
    public String getSakKeisokuNm() {
        return sakKeisokuNm;
    }

    /**
     * <p>[概 要] 比較先･計測内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeisokuNm 比較先･計測内容名称
     */
    public void setSakKeisokuNm(String newSakKeisokuNm) {
        sakKeisokuNm = newSakKeisokuNm;
    }

    /**
     * <p>[概 要] 比較先･計測端子種別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･計測端子種別CD
     */
    public int getSakKeisokutansisbtCd() {
        return sakKeisokutansisbtCd;
    }

    /**
     * <p>[概 要] 比較先･計測端子種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeisokutansisbtCd 比較先･計測端子種別CD
     */
    public void setSakKeisokutansisbtCd(int newSakKeisokutansisbtCd) {
        sakKeisokutansisbtCd = newSakKeisokutansisbtCd;
    }

    /**
     * <p>[概 要] 比較先･計測単位CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･計測単位CD
     */
    public int getSakKeisokutaniCd() {
        return sakKeisokutaniCd;
    }

    /**
     * <p>[概 要] 比較先･計測単位CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeisokutaniCd 比較先･計測単位CD
     */
    public void setSakKeisokutaniCd(int newSakKeisokutaniCd) {
        sakKeisokutaniCd = newSakKeisokutaniCd;
    }

    /**
     * <p>[概 要] 比較先･計測単位名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･計測単位名称
     */
    public String getSakKeisokutaniNm() {
        return sakKeisokutaniNm;
    }

    /**
     * <p>[概 要] 比較先･計測単位名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeisokutaniNm 比較先･計測単位名称
     */
    public void setSakKeisokutaniNm(String newSakKeisokutaniNm) {
        sakKeisokutaniNm = newSakKeisokutaniNm;
    }

    /**
     * <p>[概 要] 比較先･極性を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･極性
     */
    public String getSakKyokusei() {
        return sakKyokusei;
    }

    /**
     * <p>[概 要] 比較先･極性を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKyokusei 比較先･極性
     */
    public void setSakKyokusei(String newSakKyokusei) {
        sakKyokusei = newSakKyokusei;
    }

    /**
     * <p>[概 要] 比較先･計測値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･計測値
     */
    public BigDecimal getSakKeisoku() {
        return sakKeisoku;
    }

    /**
     * <p>[概 要] 比較先･計測値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeisoku 比較先･計測値
     */
    public void setSakKeisoku(BigDecimal newSakKeisoku) {
        sakKeisoku = newSakKeisoku;
    }

    /**
     * <p>[概 要] 比較先･計測値エラーコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･計測値エラーコード
     */
    public int getSakKeisokuErrCd() {
        return sakKeisokuErrCd;
    }

    /**
     * <p>[概 要] 比較先･計測値エラーコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeisokuErrCd 比較先･計測値エラーコード
     */
    public void setSakKeisokuErrCd(int newSakKeisokuErrCd) {
        sakKeisokuErrCd = newSakKeisokuErrCd;
    }

    /**
     * <p>[概 要] 比較先･計測値エラー名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 比較先･計測値エラー名称
     */
    public String getSakKeisokuErrNm() {
        return sakKeisokuErrNm;
    }

    /**
     * <p>[概 要] 比較先･計測値エラー名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSakKeisokuErrNm 比較先･計測値エラー名称
     */
    public void setSakKeisokuErrNm(String newSakKeisokuErrNm) {
        sakKeisokuErrNm = newSakKeisokuErrNm;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{");
        sb.append("sotiId = ");
        sb.append(sotiId);
        sb.append(", motKeisokuCd = ");
        sb.append(motKeisokuCd);
        sb.append(", motKeisokuNm = ");
        sb.append(motKeisokuNm);
        sb.append(", motKeisokutansisbtCd = ");
        sb.append(motKeisokutansisbtCd);
        sb.append(", motKeisokutaniCd = ");
        sb.append(motKeisokutaniCd);
        sb.append(", motKeisokutaniNm = ");
        sb.append(motKeisokutaniNm);
        sb.append(", motKyokusei = ");
        sb.append(motKyokusei);
        sb.append(", motKeisoku = ");
        sb.append(motKeisoku);
        sb.append(", motKeisokuErrCd = ");
        sb.append(motKeisokuErrCd);
        sb.append(", motKeisokuErrNm = ");
        sb.append(motKeisokuErrNm);
        sb.append(", sakKeisokuCd = ");
        sb.append(sakKeisokuCd);
        sb.append(", sakKeisokuNm = ");
        sb.append(sakKeisokuNm);
        sb.append(", sakKeisokutansisbtCd = ");
        sb.append(sakKeisokutansisbtCd);
        sb.append(", sakKeisokutaniCd = ");
        sb.append(sakKeisokutaniCd);
        sb.append(", sakKeisokutaniNm = ");
        sb.append(sakKeisokutaniNm);
        sb.append(", sakKyokusei = ");
        sb.append(sakKyokusei);
        sb.append(", sakKeisoku = ");
        sb.append(sakKeisoku);
        sb.append(", sakKeisokuErrCd = ");
        sb.append(sakKeisokuErrCd);
        sb.append(", sakKeisokuErrNm = ");
        sb.append(sakKeisokuErrNm);
        sb.append("}");

        return sb.toString();

    }
}

/*
 * $Log: MeasSnapInfoGetRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
