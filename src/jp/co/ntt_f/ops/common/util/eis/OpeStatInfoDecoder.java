package jp.co.ntt_f.ops.common.util.eis;

import java.io.ByteArrayInputStream;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import jp.co.ntt_f.ops.base.message.eis.conversion.AbstractByteArrayDecoder;
import jp.co.ntt_f.ops.base.message.eis.conversion.IByteArrayDecoder;
import jp.co.ntt_f.ops.base.message.eis.conversion.IStringEncoder;
import jp.co.ntt_f.ops.base.message.eis.conversion.MureJISDecoder;
import jp.co.ntt_f.ops.base.message.eis.conversion.MS932Encoder;

/**
 * <p>[概 要] 運転状態情報のデコーダです。</p>
 * <p>[詳 細] MURE/IMRE から受信した運転状態情報を文字列に変換します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public class OpeStatInfoDecoder extends AbstractByteArrayDecoder {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoDecoder.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 形式とデータ長のマッピングです。
     */
    private static final Map OPE_STAT_INFO_SIZE;

    static {
        Map map = new HashMap();
        map.put("1", new Integer(10));
        map.put("2", new Integer(3));
        map.put("3", new Integer(9));
        map.put("4", new Integer(-1));
        map.put("5", new Integer(19));
        map.put("6", new Integer(-1));

        OPE_STAT_INFO_SIZE = Collections.unmodifiableMap(map);
    }

    /**
     * デコーダです。
     */
    private static final IByteArrayDecoder DECODER = new MureJISDecoder();

    /**
     * エンコーダです。
     */
    private static final IStringEncoder ENCODER = new MS932Encoder();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatInfoDecoder() {
    }

    /**
     * <p>[概 要] バイト配列をデコードし、新しい文字列を生成します。</p>
     * <p>[詳 細] バイト配列の終端に到達するまで以下の処理を繰り返し実行して
     *            新しい文字列を生成するための文字列バッファを構築します。
     *            返される文字列は文字列バッファから生成した新しい文字列となります。</p>
     * <ol type="1">
     * <li>バイト配列から形式を取得します。</li>
     * <li>形式ごとにあらかじめ定められたデータ長を取得します。</li>
     * <li>形式からデータ長を決定できない場合は、さらにバイト配列からサイズを
     *     取得し、得られたサイズをデータ長とします。</li>
     * <li>バイト配列からデータを取得します。データ長については上記で決定したものを
     *     使用します。</li>
     * <li>上記においてバイト配列から取得した内容を全て文字列に変換し、
     *     文字列バッファに追加します。</li>
     * </ol>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>引数のバイト配列が null の場合は null を返します。</li>
     * <li>可変長データのサイズについては自動的にシフトコードの長さが差し引かれます。</li>
     * </ol>
     * @param bytes デコード対象のバイト配列
     * @param offset デコードの開始位置
     * @param length デコードするバイト数
     * @return デコード結果の文字列
     * @throws IllegalArgumentException 形式が想定外だった場合、またはバイト配列の
     *         長さが正しくないために文字列への変換に失敗した場合
     */
    public String decode(byte[] bytes, int offset, int length) {

        if (bytes == null) {
            return null;
        }

        ByteArrayInputStream in = new ByteArrayInputStream(bytes, offset, length);
        byte[] formatBuffer = new byte[1];
        byte[] sizeBuffer = new byte[2];
        StringBuffer sb = new StringBuffer();
        NumberFormat sizeFormatter = new DecimalFormat("00");

        while (in.read(formatBuffer, 0, formatBuffer.length) != -1) {
            // バイト配列から形式を取得する
            String format = DECODER.decode(formatBuffer);

            // 取得した形式に対応するデータ長を取得する
            int dataSize = getDataSize(format);
            boolean isVariableLength = (dataSize == -1);

            if (isVariableLength) {
                // 可変長データの場合はさらにバイト配列からサイズを取得する
                if (in.read(sizeBuffer, 0, sizeBuffer.length) == sizeBuffer.length) {
                    dataSize = Integer.parseInt(DECODER.decode(sizeBuffer));
                } else {
                    throw new IllegalArgumentException("Could not get a size");
                }
            }

            byte[] dataBuffer = new byte[dataSize];

            // バイト配列からデータ長分のデータを取得する
            if (in.read(dataBuffer, 0, dataBuffer.length) < dataBuffer.length) {
                throw new IllegalArgumentException("Could not get a data");
            }

            // 取得したデータを文字列に変換する
            String data = DECODER.decode(dataBuffer);

            // これまでに取得した形式、サイズ、データを文字列バッファに追加する
            sb.append(format);

            if (isVariableLength) {
                // サイズについては元のサイズからシフトコードの分を差し引いておく
                byte[] encodeBuffer = ENCODER.encode(data);
                sb.append(sizeFormatter.format(encodeBuffer.length));
            }

            sb.append(data);

        }

        return new String(sb);

    }

    /**
     * <p>[概 要] 形式ごとのデータ長を返します。</p>
     * <p>[詳 細] 指定された形式のデータ長を返します。</p>
     * <p>[備 考] 形式のデータ長が可変長の場合は -1 を返します。</p>
     * @param format 形式
     * @return データ長
     * @throws IllegalArgumentException 想定外の形式が指定された場合
     */
    protected int getDataSize(String format) {

        if (OPE_STAT_INFO_SIZE.containsKey(format)) {
            return ((Integer)OPE_STAT_INFO_SIZE.get(format)).intValue();
        } else {
            throw new IllegalArgumentException("Unknown format : " + format);
        }

    }

    /**
     * <p>[概 要] エンコーディング名を返します。</p>
     * <p>[詳 細] このメソッドはサポートされません。
     *            呼び出されても java.lang.UnsupportedOperationException をスローします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンコーディング名
     * @throws UnsupportedOperationException このメソッドを呼び出した場合
     */
    protected String getEncodingName() {
        throw new UnsupportedOperationException();
    }

}

/*
 * $Log: OpeStatInfoDecoder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
