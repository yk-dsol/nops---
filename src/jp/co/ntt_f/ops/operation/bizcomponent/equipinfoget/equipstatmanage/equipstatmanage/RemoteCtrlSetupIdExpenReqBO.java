package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 遠隔制御設定ID払出要求電文クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public class RemoteCtrlSetupIdExpenReqBO extends AbstractEquipStatManageBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlSetupIdExpenReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 画面IDです。
     */
    private String gamenId;

    /**
     * セッションIDです。
     */
    private String sessionId;

    /**
     * 保守Web識別フラグです。
     */
    private int hwebFlg = NullValueConstants.INT_NULL;

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 制御区分です。
     */
    private int contlKbn = NullValueConstants.INT_NULL;

    /**
     * 制御･リレー番号です。
     */
    private int seigyoRelayNo = NullValueConstants.INT_NULL;

    /**
     * 遠隔制御項目です。
     */
    private String seigyokomoku;

    /**
     * デバイス識別フラグです。
     */
    private int divSbtFlg = NullValueConstants.INT_NULL;

    /**
     * 実施者所属会社名称です。
     */
    private String jissiKaiNm;

    /**
     * 実施者所属部署名称です。
     */
    private String jissiBunmNm;

    /**
     * 実施者名です。
     */
    private String jissiNm;

    /**
     * ユーザ区分名称です。
     */
    private String userkbnNm;

    /**
     * 要求管理IDです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteCtrlSetupIdExpenReqBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public RemoteCtrlSetupIdExpenReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 画面IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面ID
     */
    public String getGamenId() {
        return gamenId;
    }

    /**
     * <p>[概 要] 画面IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGamenId 画面ID
     */
    public void setGamenId(String newGamenId) {
        gamenId = newGamenId;
    }

    /**
     * <p>[概 要] セッションIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セッションID
     */
    public String getSessionId() {
        return sessionId;
    }

    /**
     * <p>[概 要] セッションIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSessionId セッションID
     */
    public void setSessionId(String newSessionId) {
        sessionId = newSessionId;
    }

    /**
     * <p>[概 要] 保守Web識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守Web識別フラグ
     */
    public int getHwebFlg() {
        return hwebFlg;
    }

    /**
     * <p>[概 要] 保守Web識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHwebFlg 保守Web識別フラグ
     */
    public void setHwebFlg(int newHwebFlg) {
        hwebFlg = newHwebFlg;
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
     * <p>[概 要] 制御区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御区分
     */
    public int getContlKbn() {
        return contlKbn;
    }

    /**
     * <p>[概 要] 制御区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContlKbn 制御区分
     */
    public void setContlKbn(int newContlKbn) {
        contlKbn = newContlKbn;
    }

    /**
     * <p>[概 要] 制御･リレー番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御･リレー番号
     */
    public int getSeigyoRelayNo() {
        return seigyoRelayNo;
    }

    /**
     * <p>[概 要] 制御･リレー番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoRelayNo 制御･リレー番号
     */
    public void setSeigyoRelayNo(int newSeigyoRelayNo) {
        seigyoRelayNo = newSeigyoRelayNo;
    }

    /**
     * <p>[概 要] 遠隔制御項目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目
     */
    public String getSeigyokomoku() {
        return seigyokomoku;
    }

    /**
     * <p>[概 要] 遠隔制御項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyokomoku 遠隔制御項目
     */
    public void setSeigyokomoku(String newSeigyokomoku) {
        seigyokomoku = newSeigyokomoku;
    }

    /**
     * <p>[概 要] デバイス識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return デバイス識別フラグ
     */
    public int getDivSbtFlg() {
        return divSbtFlg;
    }

    /**
     * <p>[概 要] デバイス識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDivSbtFlg デバイス識別フラグ
     */
    public void setDivSbtFlg(int newDivSbtFlg) {
        divSbtFlg = newDivSbtFlg;
    }

    /**
     * <p>[概 要] 実施者所属会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実施者所属会社名称
     */
    public String getJissiKaiNm() {
        return jissiKaiNm;
    }

    /**
     * <p>[概 要] 実施者所属会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJissiKaiNm 実施者所属会社名称
     */
    public void setJissiKaiNm(String newJissiKaiNm) {
        jissiKaiNm = newJissiKaiNm;
    }

    /**
     * <p>[概 要] 実施者所属部署名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実施者所属部署名称
     */
    public String getJissiBunmNm() {
        return jissiBunmNm;
    }

    /**
     * <p>[概 要] 実施者所属部署名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJissiBunmNm 実施者所属部署名称
     */
    public void setJissiBunmNm(String newJissiBunmNm) {
        jissiBunmNm = newJissiBunmNm;
    }

    /**
     * <p>[概 要] 実施者名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実施者名
     */
    public String getJissiNm() {
        return jissiNm;
    }

    /**
     * <p>[概 要] 実施者名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJissiNm 実施者名
     */
    public void setJissiNm(String newJissiNm) {
        jissiNm = newJissiNm;
    }

    /**
     * <p>[概 要] ユーザ区分名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分名称
     */
    public String getUserkbnNm() {
        return userkbnNm;
    }

    /**
     * <p>[概 要] ユーザ区分名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserkbnNm ユーザ区分名称
     */
    public void setUserkbnNm(String newUserkbnNm) {
        userkbnNm = newUserkbnNm;
    }

    /**
     * <p>[概 要] 要求管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ID
     */
    public long getYoukyukId() {
        return youkyukId;
    }

    /**
     * <p>[概 要] 要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ID
     */
    public void setYoukyukId(long newYoukyukId) {
        youkyukId = newYoukyukId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", gamenId = ");
        sb.append(gamenId);
        sb.append(", sessionId = ");
        sb.append(sessionId);
        sb.append(", hwebFlg = ");
        sb.append(hwebFlg);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", contlKbn = ");
        sb.append(contlKbn);
        sb.append(", seigyoRelayNo = ");
        sb.append(seigyoRelayNo);
        sb.append(", seigyokomoku = ");
        sb.append(seigyokomoku);
        sb.append(", divSbtFlg = ");
        sb.append(divSbtFlg);
        sb.append(", jissiKaiNm = ");
        sb.append(jissiKaiNm);
        sb.append(", jissiBunmNm = ");
        sb.append(jissiBunmNm);
        sb.append(", jissiNm = ");
        sb.append(jissiNm);
        sb.append(", userkbnNm = ");
        sb.append(userkbnNm);
        sb.append(", youkyukId = ");
        sb.append(youkyukId);

        return sb.toString();

    }
}

/*
 * $Log: RemoteCtrlSetupIdExpenReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */